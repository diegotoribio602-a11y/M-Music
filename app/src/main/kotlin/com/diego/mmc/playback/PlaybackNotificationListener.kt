/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.diego.mmc.playback

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.media3.common.Player
import com.diego.mmc.constants.PauseOnNotificationKey
import com.diego.mmc.utils.dataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber

/**
 * M Music v1.9 (#15): pausar cuando llega algo.
 *
 * Cuando llega una notificación (o una nota de voz) y el ajuste está
 * activo, la música se pausa para que Diego pueda escuchar lo que llegó.
 * No se reanuda sola: él vuelve a darle a reproducir cuando quiera.
 *
 * Las notificaciones de la propia M Music no pausan (son las de su
 * propio reproductor). Funciona solo si Diego da el permiso de acceso a
 * notificaciones en los ajustes del teléfono; sin ese permiso el servicio
 * no recibe nada y la función queda apagada.
 */
class PlaybackNotificationListener : NotificationListenerService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val notification = sbn ?: return
        if (notification.packageName == packageName) return
        scope.launch {
            try {
                val enabled = dataStore.data.first()[PauseOnNotificationKey] ?: false
                if (!enabled) return@launch
                val player = NotificationPauseController.player ?: return@launch
                if (player.isPlaying) {
                    withContext(Dispatchers.Main) {
                        player.pause()
                    }
                }
            } catch (e: Exception) {
                Timber.tag(TAG).w(e, "Could not pause on notification")
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "PlaybackNotificationListener"
    }
}

/**
 * M Music v1.9 (#15): aquí guarda el servicio de música el reproductor
 * activo, para que el escucha de notificaciones pueda pausarlo. Se pone
 * al arrancar el reproductor y se limpia al apagarlo.
 */
object NotificationPauseController {
    var player: Player? = null
}
