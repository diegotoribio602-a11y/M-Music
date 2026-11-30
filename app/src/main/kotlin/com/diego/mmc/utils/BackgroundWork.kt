package com.diego.mmc.utils

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.diego.mmc.constants.SongSortType
import com.diego.mmc.db.MusicDatabase
import com.diego.mmc.playback.DownloadUtil
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import timber.log.Timber
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.concurrent.TimeUnit

/**
 * M Music v1.9 (#73, #53): trabajo en segundo plano — respaldo
 * automático diario y escucha sin conexión programada. Los workers no
 * pueden usar @HiltWorker sin más configuración, así que toman las
 * dependencias con un EntryPoint de Hilt.
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface BackgroundWorkEntryPoint {
    fun database(): MusicDatabase
    fun downloadUtil(): DownloadUtil
}

/**
 * M Music v1.9 (#73): respaldo automático diario. Escribe el mismo
 * respaldo que "Crear respaldo" en filesDir/auto-backups/ con la fecha
 * del día y guarda solo los últimos 5.
 */
class AutoBackupWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        return try {
            val entryPoint =
                EntryPointAccessors.fromApplication(applicationContext, BackgroundWorkEntryPoint::class.java)
            val dir = File(applicationContext.filesDir, "auto-backups").apply { mkdirs() }
            val date = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val file = File(dir, "respaldo-$date.zip")
            FileOutputStream(file).use { output ->
                BackupWriter.writeBackup(applicationContext, entryPoint.database(), output)
            }
            dir.listFiles()?.sortedByDescending { it.lastModified() }?.drop(5)?.forEach { it.delete() }
            Timber.tag("AutoBackup").i("Auto backup written: ${file.name}")
            Result.success()
        } catch (e: Exception) {
            Timber.tag("AutoBackup").e(e, "Auto backup failed")
            Result.retry()
        }
    }
}

/**
 * M Music v1.9 (#53): escucha sin conexión programada. Una vez al día,
 * con Wi-Fi, descarga las 20 canciones que más escucha el usuario para
 * que estén disponibles sin internet.
 */
class OfflineListeningWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        return try {
            val entryPoint =
                EntryPointAccessors.fromApplication(applicationContext, BackgroundWorkEntryPoint::class.java)
            val topSongs =
                entryPoint.database().songs(SongSortType.PLAY_TIME, true).first().take(20)
            topSongs.forEach { entryPoint.downloadUtil().download(it.song) }
            Timber.tag("OfflineListening").i("Scheduled offline listening: ${topSongs.size} songs queued")
            Result.success()
        } catch (e: Exception) {
            Timber.tag("OfflineListening").e(e, "Scheduled offline listening failed")
            Result.retry()
        }
    }
}

/**
 * M Music v1.9 (#73, #53): enciende o apaga el trabajo programado.
 */
object BackgroundWorkScheduler {
    private const val AUTO_BACKUP_WORK = "auto_backup"
    private const val OFFLINE_LISTENING_WORK = "offline_listening"

    fun setAutoBackupEnabled(context: Context, enabled: Boolean) {
        val workManager = WorkManager.getInstance(context)
        if (enabled) {
            val request =
                PeriodicWorkRequestBuilder<AutoBackupWorker>(1, TimeUnit.DAYS)
                    .setConstraints(
                        Constraints.Builder()
                            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                            .build(),
                    )
                    .build()
            workManager.enqueueUniquePeriodicWork(
                AUTO_BACKUP_WORK,
                ExistingPeriodicWorkPolicy.UPDATE,
                request,
            )
        } else {
            workManager.cancelUniqueWork(AUTO_BACKUP_WORK)
        }
    }

    fun setOfflineListeningEnabled(context: Context, enabled: Boolean) {
        val workManager = WorkManager.getInstance(context)
        if (enabled) {
            val request =
                PeriodicWorkRequestBuilder<OfflineListeningWorker>(1, TimeUnit.DAYS)
                    .setConstraints(
                        Constraints.Builder()
                            .setRequiredNetworkType(NetworkType.UNMETERED)
                            .build(),
                    )
                    .build()
            workManager.enqueueUniquePeriodicWork(
                OFFLINE_LISTENING_WORK,
                ExistingPeriodicWorkPolicy.UPDATE,
                request,
            )
        } else {
            workManager.cancelUniqueWork(OFFLINE_LISTENING_WORK)
        }
    }
}
