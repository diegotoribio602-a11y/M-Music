# BUILD LOG — M Music 1.0 (fork of Metrolist v13.7.0)

## Status: ✅ v1.9 APK BUILT & VERIFIED — 2026-11-30 ~21:02 CST (run 46511048524)

- v1.9 APK: `~/workspace/musica-mmc/apk-1.9/app-foss-release.apk`, 27,522,365 bytes
  - MD5 `b2b3f17333fdbcdf4c5d0daa2617c8be`, SHA-256 `3e33b3173f3430e8a4a1c603afd6b1cc8fdce97922879a8b73070ca648131792`
  - package `com.diego.mmc`, versionCode `10`, versionName `1.9+0ec8aa3` (base 1.9 + build-commit suffix, upstream convention; commit 0ec8aa3), label "M Music", compileSdk 37, targetSdk 36
  - Signed v2 scheme; cert SHA-256 `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31` (matches the persistent key — installs over v1.8)
  - apksigner verify: exit 0; new class confirmed in dex (`PlaybackNotificationListener`); new strings confirmed (`announce_events`, `pause_on_notification`, `weekly_spoken_summary` in dex; `anniversary_month_one`, `anniversary_year_one`, `announce_timer_started`, `app_volume` in resources)
- v1.8 APK (previous): `~/workspace/musica-mmc/apk-1.8/app-foss-release.apk`, 27,248,503 bytes
  - MD5 `05ffd49a1c5ad9a6a0e82da68780208f`, SHA-256 `84d84adf6df630d185f0bfbc65e1477e8b14870f69dbc03fc6c4af8c42a6406e`
  - package `com.diego.mmc`, versionCode `9`, versionName `1.8+57c982f` (base 1.8 + build-commit suffix, upstream convention; commit 57c982f), label "M Music", compileSdk 37, targetSdk 36
  - Signed v2 scheme; cert SHA-256 `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31` (matches the persistent key — installs over v1.7)
  - apksigner verify: exit 0; new classes confirmed in dex (PlaylistFolderEntity, AudioFileExporter, VoiceAnnouncer, MemoriesScreen, MemoriesViewModel; `playlist_folder` table strings present)
- v1.7 APK (previous): `~/workspace/musica-mmc/apk-1.7/app-foss-release.apk`, 27,191,883 bytes
  - MD5 `ceabfd1e36ae7ce6771f974671f65716`, SHA-256 `b8fa5a13324f47163c665d14ee0486d8f3cdd5ba82d7a5f36d95f9c1fde36c6a`
  - package `com.diego.mmc`, versionCode `8`, versionName `1.7+4306e6a` (base 1.7 + build-commit suffix, upstream convention; commit 4306e6a), label "M Music", compileSdk 37, targetSdk 36
  - Signed v2 scheme; cert SHA-256 `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31` (matches the persistent key — installs over v1.6)
  - apksigner verify: exit 0
- v1.6 APK (previous): `~/workspace/musica-mmc/apk-1.6/app-foss-release.apk`, 27,191,879 bytes
  - MD5 `a7140eb7bb2221338b2c701a20dab474`, SHA-256 `9cb2f66787c7bcd261c0c03d8f99947d58c83e2daa9608ace72a4e6e4a984bd6`
  - package `com.diego.mmc`, versionCode `7`, versionName `1.6+db2a2bd` (base 1.6 + build-commit suffix, upstream convention; commit db2a2bd), label "M Music", compileSdk 37, targetSdk 36
  - Signed v2 scheme; cert SHA-256 `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31` (matches the persistent key — installs over v1.5)
  - apksigner verify: exit 0; "Descargar" string confirmed in APK (12 occurrences via aapt2)
- v1.5 APK (previous): `~/workspace/musica-mmc/apk-1.5/app-foss-release.apk`, 27,191,879 bytes
  - MD5 `bb42793c7855a50742ac8300092b86b2`, SHA-256 `274b95c592ba7714ff15c6088a856dfc6c6acc688dca55d7ec7aca70b61baa15`
  - package `com.diego.mmc`, versionCode `6`, versionName `1.5+b810306` (base 1.5 + build-commit suffix, upstream convention; commit b810306), label "M Music", compileSdk 37, targetSdk 36
  - Signed v2 scheme; cert SHA-256 `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31` (matches the persistent key — installs over v1.4)
  - apksigner verify: exit 0; "Abrir teclado" string confirmed in APK via aapt2
  - Note: byte size identical to v1.4 (27,191,879) is coincidence — MD5 differs and versionCode is 6; the build is from commit b810306 (run 16, 46467839625, ~9m).
- v1.4 APK (previous): `~/workspace/musica-mmc/apk-1.4/app-foss-release.apk`, 27,191,879 bytes, MD5 `d28e56b4ec430f1ee028c61d7904f809`, versionCode `5`, versionName `1.4+d6d4aa4`, same key, apksigner verify exit 0 (run 15, 46462079423, ~9m).
- v1.3 APK (previous): `~/workspace/musica-mmc/apk-1.3/app-foss-release.apk`, 27,184,139 bytes, MD5 `29b2d9ac12ca0176fcb2f9f6d349c583`, versionCode `4`, versionName `1.3+4c057ec`, same key, apksigner verify exit 0 (run 14, 46455003828, 6m56s).
- v1.2 APK (previous): `~/workspace/musica-mmc/apk-1.2/app-foss-release.apk`, 27,182,287 bytes, MD5 `e012dede7345b913ab234ba4fb2019fc`, versionCode `3`, versionName `1.2+9f7297f`, same key, apksigner verify exit 0 (run 13, 46439922700, 7m42s).
- v1.1 APK (previous): `~/workspace/musica-mmc/apk-1.1/app-foss-release.apk`, 27,182,283 bytes, MD5 `10a9abcce93c84bc96f081dfeb4c2fab`, versionCode `2`, versionName `1.1+ca54426`, same key, apksigner verify exit 0 (run 12, 46432008334, 9m29s).
- v1.0 APK (previous): `~/workspace/musica-mmc/apk-1.0/app-foss-release.apk`, 27,188,435 bytes, MD5 `cc765398e652720665f89a6558dd1036`, versionCode `1`, versionName `1.0+982547c`, same key, apksigner verify exit 0 (run 11, 46424125437, 7m22s).
- NO GitHub release created for M-Music (per instruction); the parent verifies and delivers.
- The local sandbox Gradle loopback block is still present (see "Blocker" below) — the APK was built on GitHub Actions instead. The code is ready; the blocker is a sandbox permission, not the code. See "Blocker" below for the exact cause and remedy.

- App label: **M Music** (not MMC — corrected by Diego 16:51 CST 2026-11-29)
- Package: `com.diego.mmc`
- Version: versionName `1.0`, versionCode `1`
- Base: Metrolist tag v13.7.0 (GPL-3.0; LICENSE file present in the fork)
- Signing key: `~/workspace/musica-mmc/mmc-release.keystore` (chmod 600, NEVER delete/replace)
  - Alias: `mmc`
  - Cert SHA-256: `61:10:12:D0:29:C3:7E:3F:80:3C:1B:F1:DB:A6:E8:C7:C9:47:62:41:F4:C9:B6:BD:97:D0:30:8B:57:1C:F9:31`
  - Valid: 2026-11-29 → 2054-04-16
  - Signing config in `app/build.gradle.kts` reads `mmc-signing.properties` (chmod 600).
- Build command (correct): `JAVA_HOME=~/jdk/jdk21 /home/hatch/gradle/gradle-9.7.0/bin/gradle :app:assembleFossRelease --no-daemon`
  - Gradle 9.7.0 (AGP 9.3.1 requires Gradle 9.x; the 8.11.1 binary in ~/gradle will NOT work).
  - JDK 21 required (project uses Java 21 + jvmToolchain(21)); JDK 17 fails with a
    toolchain-download error. Gradle wrapper (`./gradlew`) does NOT work here — it tries
    to download the distribution over HTTPS and fails; use the installed 9.7.0 binary.
  - Dependencies resolve from the local repo `~/workspace/musica-mmc/local-repo/`
    (settings.gradle.kts); no network downloads needed for the build itself.
  - NOTE: the Gradle client runs as root, so its user home is /root/.gradle (not
    /home/hatch/.gradle). Daemon logs live in /root/.gradle/daemon/9.7.0/.

## v1.9 — Segundo grupo de funciones de Mili Music + huella (commits baf6bb1, b92cf23, cebca0f, 8c7e1bf, 2aa1dc5, de381d9, 0ec8aa3; run 46511048524 ✅ ~7m)

Diego pidió el 2026-11-30 13:49 CST la huella para bloquear la aplicación, y después (14:12, 14:34, 14:35, 14:41 CST) la descarga en lote de listas, la descarga de álbum completo visible, "Mis archivos" (v2.0) y más funciones del inventario. Full analysis: `~/workspace/musica-mmc/FUNCIONES-FALTANTES-v18.md`. Mili Music's code is closed — everything below is reimplemented from scratch, Mili Music used only as the reference for WHAT each function does.

### What was added (16 items)

**Huella (lo primero que pidió Diego):**
- **#147 Bloquear la aplicación (huella o PIN)** — nuevo `utils/BiometricAuth.kt` (BiometricPrompt con huella; PIN del teléfono vía KeyguardManager como alternativa; helpers `rememberBiometricAuth()`, `runWithAuth()`), `ui/screens/settings/AppLock.kt` (`AppLockGate` + `AppLockScreen`: fondo negro, texto blanco, icono de candado, lanza el prompt al abrir, botón "Desbloquear" para reintentar; se vuelve a bloquear al salir de la app con ON_PAUSE; no se vuelve a pedir si el bloqueo se activó en esta misma sesión), `MainActivity` envuelve `MetrolistApp` con `AppLockGate`. Interruptor en Ajustes → Privacidad → Seguridad (comprueba `canAuthenticate()` antes; si no hay huella ni bloqueo de pantalla configurado muestra el diálogo `app_lock_no_biometric`). Apagado por defecto.
- **#64 Pedir la huella para descargar audio** — interruptor en Ajustes del reproductor (apagado por defecto); los 4 puntos de exportación de audio como archivo (SongMenu, PlayerMenu, AlbumMenu, PlaylistMenu) pasan por `runWithAuth`: si está activo pide la huella antes de exportar, si no exporta directo; si se cancela la huella muestra el aviso `fingerprint_cancelled`.

**Segundo grupo (del inventario):**
- **#24 Listas inteligentes con palabras normales** — botón "Lista inteligente" en Biblioteca → Listas; `LibraryPlaylistsViewModel.createSmartPlaylist(description, onResult)` + `parseSmartPlaylistDescription` / `SmartPlaylistRule` en `viewmodels/LibraryViewModels.kt`: entiende número (por defecto 25, máx 200), favoritas, más escuchadas, recientes, sin reproducir, descargadas, cortas (<3 min), largas (>5 min), "de <artista>" y palabras libres contra título/artista (normalizado). Crea lista local (sin sincronizar con YouTube).
- **#19 Búsqueda avanzada en la biblioteca** — botón de filtros en Biblioteca → Canciones (`AdvancedSearchDialog`: artista, año, duración corta/larga, favoritas, descargadas, sin reproducir); el icono se tiñe con el color primario cuando hay filtros activos.
- **#53 Escuchar sin conexión programado** — `utils/BackgroundWork.kt`: `OfflineListeningWorker` (WorkManager diario, solo Wi-Fi `NetworkType.UNMETERED`, las 20 más escuchadas por `totalPlayTime`); interruptor en Ajustes del reproductor.
- **#82 Exportar ecualizadores** — `EQViewModel.exportProfilesJson()` / `importProfilesJson()` (kotlinx.serialization, mismo formato que la lista guardada en SharedPreferences `nanosonic_eq_profiles`); menú + en la pantalla del ecualizador: exportar a `ecualizador-perfiles.json` (SAF CreateDocument) e importar (GetContent `application/json`); al importar se mezclan con los que ya hay.
- **#73 Respaldo automático** — `utils/BackupWriter.kt` extraído del respaldo manual (ajustes + alias de artistas + base de datos + WAL/SHM, mismo zip); `AutoBackupWorker` escribe a diario en `filesDir/auto-backups/` como `respaldo-<fecha ISO>.zip` y guarda los últimos 5; interruptor en Respaldo y restauración; el respaldo manual ahora delega en `BackupWriter`.
- **#143 Modo de baja visión** — interruptor en Apariencia; `MainActivity`: letra mínima del 130% y negro puro con tema oscuro (derivado, no toca los ajustes guardados del usuario).
- **#144 Modo para daltonismo** — interruptor en Apariencia; `MainActivity`: color del tema forzado a azul seguro Okabe-Ito `0xFF0072B2`, sin extracción dinámica de color de la carátula mientras está activo.

**Pedidos de Diego durante la construcción:**
- **Descarga en lote de listas (NUEVA, fuera del inventario de 162)** — `playback/PlaylistBatchDownloader.kt` (ámbito IO propio con SupervisorJob, para que el lote largo no se corte al salir de Biblioteca; bandera `isRunning` que rechaza un segundo lote; la lista tocada va primera y después todas las demás guardadas en orden de creación; cada canción se descarga una sola vez por lote aunque esté en varias listas; aviso por lista con su nombre —el lector lo anuncia— y resumen final). Se conecta en la acción "Descargar audio como archivos" del menú de lista (después de la comprobación de huella #64): si `DownloadAllPlaylistsKey` está activo arranca el lote en vez de la lista sola. Interruptor "Descargar todas las listas" en Ajustes del reproductor, **ACTIVADO por defecto como lo pidió Diego**. Limitación: si se vuelve a lanzar el lote otro día, las canciones se vuelven a descargar (el teléfono guarda otra copia); saltar las ya guardadas y seguir con la app cerrada (WorkManager) quedan para v2.0.
- **Descarga de álbum completo VISIBLE** — la descarga de TODO el álbum SÍ existía en v1.8 (menú del álbum: "Descargar" + "Descargar audio como archivos" con forEach de todas las canciones), pero el botón que abre ese menú tenía `contentDescription = null` y Diego no lo encontraba. En v1.9: ese botón se rotuló "Menú del álbum", el de Me gusta "Me gusta"/"Quitar me gusta", y hay un botón directo y grande "Descargar álbum completo" en la pantalla del álbum (descarga todas las canciones de una vez para escuchar sin internet; si ya está descargado quita la descarga; si está descargando la cancela; la etiqueta cambia según el estado, usando el `downloadState` que ya se calculaba pero no se mostraba). Verificado en código: tanto "Descargar" como "Descargar audio como archivos" encolan TODAS las canciones del álbum. También se rotularon los botones de menú y Me gusta sin nombre en las pantallas de lista (local y en línea).

**Tercer grupo (Diego 2026-11-30 14:41 CST: "revisa qué otras funciones hay en mili music"):**
- **#98 Anunciar por voz lo que pasa** — el asistente dice "Reproduciendo" / "En pausa" (`MusicService.onIsPlayingChanged`), cuando empieza una descarga y cuántas faltan y cuando terminan todas (colección de `downloadUtil.downloads`: solo anuncia el cambio de sesión 0→N y N→0, no cada canción), y cuando se activa, se cancela o termina el temporizador (`SleepTimer.TimerEvent` → callback `onTimerEvent` en `MusicService`). Interruptor propio en Ajustes del reproductor → Asistente de voz (apagado por defecto; mismo motor TTS y voces que el anuncio de la canción). Sin dobles: no se dice "Reproduciendo" justo después del título de la canción (menos de 3 s, cubre el fundido entre canciones) y el fin del temporizador suprime el "En pausa" que vendría después.
- **#83 Volumen propio de la aplicación** — YA EXISTÍA (`playerVolume` → `player.volume`, deslizador en el menú del reproductor, independiente del volumen del sistema). En v1.9 el deslizador (`ui/component/VolumeSlider.kt`) tiene nombre para el lector de pantalla ("Volumen de la aplicación").
- **#125 Resumen semanal** — botón "Escuchar resumen de la semana" en Estadísticas junto al resumen del día (#124): cuenta los últimos 7 días (hoy incluido) con la misma consulta del resumen diario.
- **#130 Aniversarios de la aplicación** — al abrir la app, si hoy es el día del mes de la primera instalación y ha pasado al menos un mes, felicita por voz ("¡Hoy M Music cumple N meses/años contigo!") y deja una notificación (canal nuevo "anniversaries" en `App.kt`), solo una vez al día (fecha guardada en `LastAnniversaryCelebratedKey`). Si se instaló un día 31, en los meses cortos no hay aniversario ese mes.
- **#15 Pausa cuando llega algo** — nuevo `playback/PlaybackNotificationListener.kt` (`NotificationListenerService`): cuando llega una notificación o nota de voz y el ajuste está activo, pausa el reproductor (`NotificationPauseController.player`, puesto por `MusicService` al arrancar y limpiado al apagar; la pausa se hace en el hilo principal). Las notificaciones de la propia M Music no pausan. No se reanuda sola. Interruptor en Ajustes del reproductor → Varios (apagado por defecto); necesita permiso de acceso a notificaciones: al activar sin permiso abre la pantalla del sistema (`Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS`) y avisa con un mensaje. Servicio declarado en el manifiesto con `BIND_NOTIFICATION_LISTENER_SERVICE`.

**Dependencias nuevas:** `androidx.biometric:biometric:1.1.0`, `androidx.work:work-runtime-ktx:2.9.0` (en `gradle/libs.versions.toml` + `app/build.gradle.kts`); permiso `USE_BIOMETRIC` en el manifiesto. Claves nuevas en `constants/PreferenceKeys.kt`: `AppLockKey`, `RequireFingerprintForDownloadKey`, `LowVisionModeKey`, `ColorBlindModeKey`, `AutoBackupKey`, `OfflineListeningKey`, `AnnounceEventsKey`, `PauseOnNotificationKey`, `LastAnniversaryCelebratedKey`. Strings nuevos EN + ES (26).
- Version: versionCode 9 → 10, versionName "1.8" → "1.9" in `app/build.gradle.kts` (the `+0ec8aa3` suffix is the build-commit, upstream convention).
- Build: GitHub Actions run 46511048524 ✅ GREEN (~7m). Fallos previos en el camino: run 46503707542 (strings inexistentes + `normalizeForSearch` como función global), run 46504770683 (mismo código sin arreglar), run 46506512881 (`normalizeForSearch` en `LibraryViewModels` + `download(it.song)` con `SongEntity` en vez de `Song`), run 46508364621 ✅ GREEN (álbum, commit 2aa1dc5), run 46510215930 ❌ (SleepTimer: la lambda final iba al último parámetro `onTimerEvent` y chocaba con el argumento nombrado — se pasó a dos argumentos nombrados, commit 0ec8aa3). Key and secrets NOT touched. No GitHub release created for M-Music, nothing uploaded to Drive, nothing delivered to Diego — delivery is the parent's job.
- APK verified: `apk-1.9/app-foss-release.apk`, 27,522,365 bytes, MD5 `b2b3f17333fdbcdf4c5d0daa2617c8be`, SHA-256 `3e33b3173f3430e8a4a1c603afd6b1cc8fdce97922879a8b73070ca648131792`, package `com.diego.mmc`, versionCode 10, versionName `1.9+0ec8aa3`, label "M Music", compileSdk 37, same cert, apksigner verify exit 0; new class + strings confirmed in the APK.

### Deferred in v1.9 (with reason — see FUNCIONES-FALTANTES-v18.md)
- #146 borrowed mode — DEFER (overlaps app lock #147; hiding personal content needs deep UI gating).
- #74 Drive backup — DEFER (no Drive API integration; the auto-backup zip can be uploaded manually).
- #75 PIN backup — DEFER (no safe place to store an in-app PIN; app lock #147 covers the same need).
- #127 new-release alerts — DEFERRED to v1.10 FIRST (needs artist-release polling infrastructure: fetch each followed artist's latest releases via innertubex, store the known-release set, daily worker + notifications).
- #145 seasonal icons — DEFERRED to v1.10 (needs seasonal icon artwork; the current launcher icon is a fixed raster PNG).
- #45 upload own songs — CLOSED by Diego's decision (2026-11-30 14:35 CST): replaced by "Mis archivos", FIRST in v2.0. Do not retry #45.
- #89 karaoke — BLOCKED (needs a heavy on-device voice-separation model / service).
- #62 multi-part download — not attempted; #9 DJ, #84–#93 audio effects, #79/#80 EQ per device, #99/#100 voice orders and assistant without opening the app, #101–#109 routines/places/time capsules, #118–#123 notifications/remote control, #23 mood radio, #148–#156 health, #160 light mode — all in v1.10 per Diego's decision (2026-11-30 14:50 CST: all 9 remaining groups in the SAME version, v1.10, first the five groups then the other four). See FUNCIONES-FALTANTES-v18.md, section v1.10.

### Still UNVERIFIED (needs Diego's phone)
- App lock: fingerprint prompt on open, PIN fallback, re-lock on leaving the app, settings kept after update; fingerprint-for-download prompt on all 4 export points.
- Smart playlists: the plain-words parser creates the right lists; advanced search filters work; scheduled offline listening downloads the top 20 over Wi-Fi; EQ export/import round-trip; auto-backup zip appears daily and keeps the last 5; low-vision and colour-blind modes apply.
- Batch download: tapping download on ONE list downloads all saved lists in order, each song once, with per-list announcements; the toggle turns the automatic batch off.
- Album: "Menú del álbum" is announced, "Descargar álbum completo" downloads all songs at once.
- #98: "Reproduciendo"/"En pausa" spoken at the right moments (and NOT right after a song title); download session start/end spoken with counts; timer start/cancel/finish spoken.
- #15: music pauses when a notification arrives (after granting notification access); resumes only manually.
- #130: congratulation spoken + notification on the monthly anniversary day (first one: 30 Dec 2026, one month after the first install on 30 Nov 2026 — only if Diego installed v1.0 that day; the date comes from the phone's first-install time).
- #125: weekly summary speaks the last 7 days' counts.
- #83: the volume slider is announced as "Volumen de la aplicación" and changes only the app's volume.
- Install over v1.8 keeps settings and lists (DB 38→39 migration was validated in v1.8; no DB change in v1.9).

## v1.1 — Updater fix (commit ca54426, run 12 ✅ 9m29s)

**Bug (Diego, 2026-11-30 07:43 CST):** M Music 1.0 showed "Nueva versión disponible" and installed the ORIGINAL Metrolist, not M Music. Root cause verified: `Updater.kt` pointed at `https://api.github.com/repos/MetrolistGroup/Metrolist` (and `Metrolist-KMP`); since M Music is version 1.0 vs upstream 13.7.x, it always offered an "update" to the original.

**Changes (`app/src/main/kotlin/com/diego/mmc/utils/Updater.kt`, `MainActivity.kt`, `app/build.gradle.kts`, `UpdaterTest.kt`, workflow):**
- `GITHUB_API_BASE` → `https://api.github.com/repos/diegotoribio602-a11y/M-Music`. KMP check removed entirely (`KMP_LATEST_RELEASE_URL`, `KMP_APK_NAME`, `parseKmpRelease`, `getLatestKmpRelease` deleted; the `getLatestKmpRelease` call in `MainActivity.kt` removed — only the standalone update applies now).
- No-releases case handled gracefully: `getLatestRelease()` now returns `Result<ReleaseInfo?>` — a 404 from `releases/latest` returns success-with-null (no update, no error) instead of a thrown exception; `getAllReleases()` returns an empty list on 404. `checkForUpdate()` maps null → `(null, false)`. The repo has no releases yet, so v1.1 shows no update and no error.
- `versionName` is now derived from the release **tag** (`tag_name` minus `v`), not the release title — titles like "M Music 1.1" do not parse as versions and `compareVersions` would never offer the update. `description` uses `optString("body")` (a null body no longer throws).
- Asset names: `M-Music.apk` / `M-Music-<version>.apk` and the CI artifact `app-foss-release.apk` now resolve to `universal`/`foss` (the single universal FOSS APK; `BuildConfig.ARCHITECTURE` is `"universal"`). Previously `app-foss-release.apk` parsed as arch `"foss"` and never matched, so even a correct release would have offered no download URL. The old `Metrolist.apk` names no longer resolve.
- `parseAssets` changed `private` → `internal` so the rewritten `UpdaterTest.kt` covers it (M-Music asset, CI artifact, Metrolist names ignored, download-URL resolution for the current variant, version comparison). The old KMP test was removed (it tested the deleted function).
- Version bump: versionCode `1` → `2`, versionName `1.0` → `1.1` (build-commit suffix `+ca54426` applied by the workflow, same convention as v1.0). Workflow artifact renamed `M-Music-1.0` → `M-Music-1.1`.
- Run 12 (46432008334, push of ca54426) ✅ GREEN in 9m29s. APK downloaded to `apk-1.1/` and verified (see Status).

## v1.1 — Library sync diagnosis: YouTube Music playlists do not appear (Diego, 2026-11-30 07:56 CST)

**Symptom:** Diego signed into M Music 1.0 with his Google account and his own YouTube Music playlists do NOT appear — neither in Cuenta → Listas nor in Biblioteca → Listas. They DO appear in the official YouTube Music app and in Mili Music. The SAME failure happened in SimpMusic (the beta app that was plan B as the base — that is why Metrolist was chosen instead).

**What was verified in code (no guessing):**
- Both places use the SAME call: `YouTube.library("FEmusic_liked_playlists")` (`AccountViewModel.loadPlaylists()` and `SyncUtils.executeSyncSavedPlaylists()`), which calls `innerTube.browse(client = WEB_REMIX, browseId, setLogin = true)` in innertubex v0.5.2. A single point of failure.
- Sync DOES run automatically: `HomeViewModel.init` and manual refresh call `SyncUtils.tryAutoSync()` (gated on: logged in = `SAPISID` in the stored cookie, sync enabled — default on, internet, and a 30-min cooldown since the last full sync). `LibraryViewModels.refresh()` calls `performFullSyncSuspend()` (bypasses the cooldown). So "sync never runs" is NOT the cause.
- **Every failure is silent:** sync errors are only `Timber.e` (logcat); `AccountViewModel` failures go to `reportException()`, which is just `printStackTrace()`. And `YouTube.library()` returns `LibraryPage(items = emptyList())` when the response has no known renderer — treated as a SUCCESS with zero items. A failed/empty library fetch looks exactly like "no playlists" to the user, with no error anywhere.
- **The browse request carries NO PO token** (verified by inspecting the innertubex v0.5.2 bytecode: `poToken` appears only in the player path, never in `browse`). What an authenticated WEB_REMIX browse sends: POST `music.youtube.com/youtubei/v1/browse` with `X-YouTube-Client-Name/Version` (client version from July 2026 in v0.5.2), `X-Goog-Visitor-Id`, the stored cookie, `X-Goog-AuthUser`, and `Authorization: SAPISIDHASH …` (computed from the SAPISID cookie). Body context carries `dataSyncId` when logged in.
- The app's own PO-token generator (`PoTokenGenerator`, WebView BotGuard) is wired ONLY into video playback (`InnerTubeXPlayer.getPoToken`), never into browse/library requests.
- **The stack is ~3 months stale:** Metrolist v13.7.0 (2026-09-07, maintenance mode) + innertubex v0.5.2 (2026-09-02). Upstream innertubex is now v0.13.2 (2026-11-27) with 3 months of session/auth hardening; Metrolist 14.0.x (KMP rewrite) shipped 2026-11-14/19. The `browse()` shape is unchanged between v0.5.2 and v0.13.2 (no PO token on browse in either), so the fix is not a one-line browse change.
- The local-repo `innertubex-v0.5.2.jar` is a 284-byte stub (MANIFEST only); the real classes are in `innertubex-android-v0.5.2.aar` (1,728,462 bytes, 741 classes) — already noted for v1.0.

**Most probable cause:** the clean v13.7.0 + innertubex v0.5.2 authenticated WEB_REMIX browse is rejected by YouTube's current InnerTube (Nov 2026) — or returns an empty/logged-out response — because the client version is stale (July 2026) and/or the request lacks the current session/attestation material YouTube now expects for authenticated WEB clients. The failure is silent by design (see above), so it surfaces only as "no lists". Mili Music works because Estiben actively maintains his fork against YouTube's current behavior (newer InnerTube layer / fixes — closed source, so the exact difference cannot be verified, only inferred). SimpMusic failing too shows the common factor is InnerTube + authentication, not Metrolist code as such.

**What it would take to fix (in order):**
1. **Phone-side diagnosis first (required before any code fix):** capture what `YouTube.library("FEmusic_liked_playlists")` actually returns on Diego's phone — HTTP status (401/403 vs 200-empty) and whether the response contains playlist renderers. Also check: (a) does search work in M Music 1.0? (search = anonymous browse; if it works, browse itself is fine and the failure is auth-specific); (b) is the stored cookie complete (contains SAPISID and `__Secure-3PAPISID`)? These three checks pin the cause.
2. **Fix candidates:** (a) Upgrade innertubex v0.5.2 → v0.13.2 (latest stable) — the proper fix, brings 3 months of session/auth hardening and a current WEB_REMIX client; effort HIGH (v0.13.x restructured the extraction layer — KMP, new `executeRequest`/`postBounded` internals — the `innertube` wrapper may need API fixes + full regression build). (b) Try a different client for library calls (e.g. ANDROID or TVHTML5_SIMPLY instead of WEB_REMIX) in `YouTube.library()`/`libraryContinuation()` — small change, quick to test on the phone. (c) Wire a PO-token provider into browse (innertubex `browse` accepts a `PoTokenBinding`; the app would need a visitor-bound token for browse) — significant work, and unproven that browse needs it. (d) Regardless of root cause: surface sync failures to the user (visible message instead of silent Timber) and do not stamp `LastFullSyncKey` when a sync fails (today `tryAutoSync` stamps the time when enqueueing, so a failed sync still blocks retry for 30 min).
3. **NOT done in v1.1:** no speculative sync change was bundled — the v1.1 APK (updater fix) is already built and verified; an unproven sync change could break a good build. The sync fix belongs to v1.2 once the phone diagnosis pins the cause.

## v1.8 — First group of Mili Music functions reimplemented (commits 146b081 + 4 fix commits; run 46494871572 ✅ ~7m)

Diego asked 2026-11-30 12:26 CST to review which Mili Music functions M Music lacks and implement them. Full analysis: `~/workspace/musica-mmc/FUNCIONES-FALTANTES-v18.md` (162-function inventory vs v1.7; several `[E]` functions already exist in Metrolist v13.7.0 and need nothing). Mili Music's code is closed — everything below is reimplemented from scratch, Mili Music used only as the reference for WHAT each function does.

### What was added (15 functions)
- **#36 Playlist folders** — new `playlist_folder` table (`PlaylistFolderEntity`, id `PF` + 8 random chars) + nullable `folderId` on `PlaylistEntity`; Room DB version 38 → 39 with `AutoMigration(38 → 39)` (validated at compile time by the green build). Biblioteca → Listas shows folders grouped under headers (name + count + Rename/Delete menu), "Sin carpeta" for ungrouped lists, "Nueva carpeta" button; PlaylistMenu has "Mover a carpeta" (EnumDialog, current folder pre-selected; user playlists only).
- **#22 "Lo que escuchabas antes"** — new Recuerdos screen (route `memories`, entry row in Biblioteca): songs played on this same month-day in past years, from the on-device history (`Event`, `strftime('%m-%d', timestamp/1000, 'unixepoch')`, ordered by total play time). Tap plays the list from that song.
- **#49 Detect duplicate songs** — same Recuerdos screen: songs with the same normalized title (LOWER(TRIM(title))) in the library, with a delete button (remove from library) and long-press menu.
- **#58 / #60 / #61 / #63 Download audio as files** — new `playback/AudioFileExporter.kt`: resolves the stream with the same `playerResponseForPlayback` call DownloadUtil uses (format pref maps OPUS→HIGH quality, M4A→LOW, AUTO→user's audio quality), downloads via OkHttp with the stream headers, saves via MediaStore to `Music/M Music` (no storage permission needed on Android 10+), filename `Artist - Title.opus/.m4a`, **no recompression by design** (stream saved as-is). Single-song export from SongMenu and PlayerMenu; batch export from AlbumMenu and PlaylistMenu (sequential, with success-count toast). Format/quality picker in PlayerSettings (AUTO / Opus / M4A).
- **#71 Unofficial-client warning** — info row in Cuenta/Ajustes de cuenta: M Music is an unofficial client; a secondary account is recommended.
- **#72 Private session** — toggle in Ajustes de privacidad next to "Pausar historial": while on, `MusicService.onPlaybackStatsReady` skips the local `Event` insert AND the YouTube history registration.
- **#142 Large text** — font-scale setting in Apariencia (100/115/130/150%, `FontScaleKey`); `MainActivity` multiplies it into `scaledDensity.fontScale`, so the whole app scales.
- **#158 Share a song with a message** — SongMenu "Compartir con mensaje": editable multi-line `TextFieldDialog` prefilled with "Estoy escuchando %1$s de %2$s en M Music: %3$s", shared via ACTION_SEND.
- **#94 / #95 / #97 Voice assistant** — new `utils/VoiceAnnouncer.kt` (Android TextToSpeech, es-MX with es fallback, rate/pitch from prefs, lazy init with 5 s timeout). `MusicService` announces the song that starts playing ("title, de artist") when enabled; PlayerSettings has the "Asistente de voz" group: announce toggle, TTS engine picker, rate (0.75/1/1.25), pitch (0.75/1/1.25), "Probar la voz" button. Engine list comes from PackageManager (`INTENT_ACTION_TTS_SERVICE` query + `<queries>` entry in the manifest — needed on API 30+), NOT from `TextToSpeech.getEngines()` (see build failures below).
- **#124 Spoken daily summary** — button at the top of Estadísticas ("Escuchar resumen del día"): queries today's event count + play time and speaks "Hoy has escuchado N canciones durante M minutos." (or "Hoy aún no has escuchado música.").
- Strings: 50 new strings in EN (`values/metrolist_strings.xml`) and ES (`values-es/metrolist_strings.xml`); no duplicates (895 EN / 893 ES).
- Version: versionCode 8 → 9, versionName "1.7" → "1.8" in `app/build.gradle.kts` (the `+57c982f` suffix is the build-commit, upstream convention).
- Build: GitHub Actions run 46494871572 ✅ GREEN (~7m, 19:35 UTC). Key and secrets NOT touched. No GitHub release created for M-Music, nothing uploaded to Drive, nothing delivered to Diego — delivery is the parent's job.
- APK verified: `apk-1.8/app-foss-release.apk`, 27,248,503 bytes, MD5 `05ffd49a1c5ad9a6a0e82da68780208f`, SHA-256 `84d84adf6df630d185f0bfbc65e1477e8b14870f69dbc03fc6c4af8c42a6406e`, package `com.diego.mmc`, versionCode 9, versionName `1.8+57c982f`, label "M Music", compileSdk 37, same cert, apksigner verify exit 0; new classes confirmed in dex.

### Still UNVERIFIED (needs Diego's phone)
- Folders: create/rename/delete/move, grouping visible in Biblioteca → Listas; install over v1.7 keeps lists (DB 38→39 auto-migration runs on first launch — Room validated it at compile time, but only the phone proves the data survives).
- Recuerdos: "Lo que escuchabas antes" shows real past songs; duplicates list finds real duplicates; delete removes from library.
- Export: tapping "Descargar audio como archivo" saves a playable file in Música/M Music; Opus/M4A choice respected; batch export of a whole album/playlist completes.
- Private session: while on, nothing is added to history/statistics.
- Font scale: whole app text grows at 115/130/150%.
- Voice assistant: the song is announced when it starts; engine picker lists the installed engines (Eloquence, Grifon, etc.); test voice speaks with the chosen rate/pitch.
- Daily summary button speaks today's count and minutes.
- Player auto-open after every song (v1.7) + download button (v1.6) still pending verdict.

### Build failures on the way (4 failed runs, all fixed in code)
- Run 46490996553: (a) extra `}` in SongMenu.kt after the share-message dialog closed the composable early (cascade of syntax errors); (b) AlbumMenu download group used `listOf(...)` with a nullable export item — changed to `listOfNotNull(...)`.
- Run 46491759724: (a) StatsScreen used `Spacer`/`width` without imports; (b) `VoiceAnnouncer.availableEngines()` called `TextToSpeech.getEngines(context)` — no such static method; (c) `LibraryPlaylistsViewModel` folder methods used `database` inside member functions but the constructor param was not a property — changed to `private val database`.
- Run 46492842767: `TextToSpeech.getEngines()` (no-arg) is an INSTANCE method, not static — proven with `javap` on android-36/android.jar. Rewrote `availableEngines()` to query PackageManager for TTS services instead (synchronous, no TTS init) and added the `TTS_SERVICE` intent to `<queries>` in the manifest (required on API 30+ or the query returns empty).
- Run 46494140365: (a) the constant is `TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE`, not `ACTION_TTS_SERVICE`; (b) `TextToSpeech.EngineInfo` has only a no-arg constructor in the public API (the 3-arg one is @hide) — construct empty and set the public `name`/`label`/`icon` fields.
- Lesson: verify Android TTS API shapes with `javap` against the local android.jar before assuming — `getEngines` and `EngineInfo` both differ from what memory suggests.

### Still missing (next versions — full list in FUNCIONES-FALTANTES-v18.md)
- v1.9 candidates: #24 smart playlists in plain words, #19 advanced library search, #53 scheduled offline listening, #82 EQ export, #73–#75 auto/Drive/PIN backup, #143 low-vision mode, #144 colour-blind mode, #146–#147 borrowed mode / app lock, #96–#100 assistant per-device voice, event announcements, voice commands, assistant without opening the app.
- Cannot reimplement cleanly: #45 upload own songs (innertubex has no upload API — blocked unless another route appears); #89 karaoke/voice removal (needs a heavy on-device voice-separation AI model / Mili Music's own service); #159 "Apoyar al desarrollador" does NOT apply (Diego is now the developer); #9 DJ mode (needs on-device BPM analysis — hard); #15 pause on incoming notifications, #118–#121 read notifications aloud (need notification-access permission); #107–#108 places (need location); #62 multi-part download and #64 fingerprint-for-download deliberately NOT in v1.8 (single-stream download with whole-file retry; no biometric gate on your own music — add if Diego asks).

## v1.7 — Player auto-opens after EVERY song, including automatic track changes (commit 4306e6a; run 18 ✅ 12m6s)

- Diego's verdict on v1.6 (30 nov 11:49 CST, audio transcribed locally): he DOES want the player to open after every song — "sí quiero que el reproductor se abra... después de cada canción que se abra solo después de cada canción el reproductor". The v1.6 deliberate limit (no re-expand on automatic track changes, to not interrupt him while browsing) is removed at his explicit request.
- Change (one line, in `app/src/main/kotlin/com/diego/mmc/MainActivity.kt`, `Player.Listener.onMediaItemTransition`): the `reason == Player.MEDIA_ITEM_TRANSITION_REASON_PLAYLIST_CHANGED` condition was removed. Now ANY transition to a non-null media item calls `playerBottomSheetState.expandSoft()` — user-picked songs (PLAYLIST_CHANGED), automatic advances (AUTO), and repeats (REPEAT) all open the full player.
- `onIsPlayingChanged` deliberately UNCHANGED: it only fires when the playing state actually changes, so it never fires on an automatic track change (playback continues); it still expands only when the sheet is DISMISSED (e.g. resumed from the notification). Expanding there whenever collapsed would also pop the player open when Diego merely presses play on the mini player to resume — not what he asked for.
- Nothing else touched: navigation, search, downloads, labels, updater, sync — all as in v1.6.
- Version: versionCode 7 → 8, versionName "1.6" → "1.7" in `app/build.gradle.kts` (the `+4306e6a` suffix is the build-commit, upstream convention).
- Build: GitHub Actions run 18 (46479242998) ✅ GREEN in 12m6s (17:58:48Z → ~18:11Z). Key and secrets NOT touched. No GitHub release created for M-Music, nothing uploaded to Drive, nothing delivered to Diego — delivery is the parent's job.
- APK verified: `apk-1.7/app-foss-release.apk`, 27,191,883 bytes, MD5 `ceabfd1e36ae7ce6771f974671f65716`, SHA-256 `b8fa5a13324f47163c665d14ee0486d8f3cdd5ba82d7a5f36d95f9c1fde36c6a`, package `com.diego.mmc`, versionCode 8, versionName `1.7+4306e6a`, label "M Music", compileSdk 37, same cert, apksigner verify exit 0.

### Still UNVERIFIED (needs Diego's phone)
- That the full player now opens after EVERY song, including when one ends and the next starts by itself.
- That v1.7 over v1.6 keeps settings (cert verified, not phone-installed).

## v1.6 — Download button in the full player + player opens automatically when music starts (commit db2a2bd; run 17 ✅ ~7m)

**Diego's verdict on v1.5 (2026-11-30 11:24 CST, voice note): "ya me funciona la aplicación con la búsqueda ya no me da problemas" — SEARCH WORKS NOW.** The v1.5 navigation fix (Buscar onClick was a no-op for screen readers) resolved it. Navigation and search untouched in v1.6.

**Diego's new requests (same voice note):** (1) "que me permita descargar contenido" — let him download songs. (2) "en cuanto la música se empieza a reproducir que por automático me permita ver el reproductor de música en ese momento para que yo pueda enfocarme en lo que se muestra en el reproductor" — when music starts, the full player must open automatically so he can focus on it: song title, Me gusta, Compartir, Descargar, shuffle, repeat, previous, next, pause/play.

**Downloads — what was found in code (no guessing):**
- The download machinery was ALREADY fully wired: `ExoDownloadService` (declared in the manifest) + `DownloadUtil` + `DownloadManager`, and the download menu items exist in `SongMenu.kt` (lines ~901–957) and `PlayerMenu.kt` (lines ~525–582) with the three states Descargar / Descargando / Eliminar descarga. But the FULL PLAYER had NO download button: `Player.kt` collected the `download` state (line 585) and never used it — a dead variable. The only way to download the playing song was opening the "Más opciones" menu. Diego explicitly listed "Descargar" among the player controls he wants to see, so the button belongs in the player itself.
- The download path resolves stream URLs through `InnerTubeXPlayer.playerResponseForPlayback()` (`DownloadUtil.dataSourceFactory`, a `ResolvingDataSource.Factory`, used by the DownloadManager) — the SAME on-device PO-token pipeline (WebView BotGuard `PoTokenGenerator`) that playback uses. This is NOT Mili Music's situation: Mili Music's downloads failed because its (server-side/stale) PO token was rejected by YouTube; here the token is generated on-device by the same code that already plays music for Diego. That does not prove a given download completes — only the phone can prove that — but there is no separate download-only token problem to fix in code.
- The existing Spanish strings were already there (`action_download` "Descargar", `downloading` "Descargando", `remove_download` "Eliminar descarga") and the v1.4 label audit had already covered the menu items; only the player button was missing.

**Changes — download button (commit db2a2bd, `ui/player/Player.kt`):**
- New design (default, `useNewPlayerDesign = true`): a third `FilledIconButton` (42 dp) in the title row next to Compartir and Me gusta. Old design: a matching 40 dp `Box` button next to Compartir. Both show the same three states, mirroring `PlayerMenu.kt`: not downloaded → download icon, "Descargar", tap = `downloadUtil.download(mediaMetadata)`; queued/downloading → `CircularProgressIndicator` with screen-reader label "Descargando" (label read in composable scope into a `val` — the v1.3 lesson: `stringResource()` cannot be called inside a `Modifier.semantics {}` lambda), tap = cancel (sendRemoveDownload); completed → offline icon, "Eliminar descarga", tap = remove download.
- `val downloadUtil = LocalDownloadUtil.current` added next to the now-used `download` state. Imports added: `Download`, `DownloadService`, `ExoDownloadService`, `CircularProgressIndicator`, `semantics`/`contentDescription`.
- Song menus unchanged — the download item was already there and labelled.

**Changes — player opens automatically (commit db2a2bd, `MainActivity.kt`, the `Player.Listener` in the `DisposableEffect`):**
- `onMediaItemTransition` with reason `PLAYLIST_CHANGED` (user picked new music — a new queue) now calls `playerBottomSheetState.expandSoft()` instead of only un-dismissing the sheet to the mini player. This is the main case Diego described: tap a song → the full player opens with all its controls in focus.
- New `onIsPlayingChanged`: if music starts while the sheet is DISMISSED (no player visible at all, e.g. resumed from the notification), it also expands. Deliberate limit: when the sheet is only COLLAPSED (mini player visible), an automatic track change does NOT re-expand it — otherwise the player would pop open on every song while Diego is browsing the library. If Diego finds the auto-open too aggressive (or wants it on every track change too), that is a one-line change in this same listener.

**Untouched:** navigation, search, updater, sync, v1.4/v1.5 labels. Version bump: versionCode `6` → `7`, versionName `1.5` → `1.6`; workflow artifact renamed `M-Music-1.5` → `M-Music-1.6`.
- Run 17 (46474230951, push of db2a2bd) ✅ GREEN in ~7m (17:31:15Z → 17:38:08Z). APK downloaded to `apk-1.6/` and verified (see Status). No GitHub release created for M-Music (per instruction); the parent verifies and delivers.

**Still UNVERIFIED (needs Diego's phone):** that tapping a song opens the full player automatically (and that it does NOT pop open again on automatic track changes while he browses); that the "Descargar" button appears in the player next to Compartir/Me gusta and announces "Descargar"; that tapping it actually downloads the song (progress → "Descargando" → "Eliminar descarga") and the song then plays offline; that v1.6 over v1.5 keeps settings (cert verified, not phone-installed). If a download fails on the phone, the data needed is: which song, whether it shows "Descargando" and then stops/errors, and whether playback of that same song works (playback and downloads share the stream-URL path, so a playback failure would point at YouTube, not at the download button).

## v1.5 — Bottom-nav never navigated for screen readers + search controls out of the TopAppBar (commit b810306; run 16 ✅ ~9m)

**Diego's report (2026-11-30 10:53 CST, on v1.4 — recorded audio, 85 s):** he enters the app (v1.4 confirmed installed), goes to "Biblioteca", then "Buscar", taps it, and "no nos abre nada, no nos abre el teclado, no nada". Swiping afterwards, the reader announces "Inicio, Me gusta, Suscrito, Reproducir, [song + artist], Estadísticas, Historial, Inicio, Aleatorio, Identificar música..." — "ya es todo, no aparece ahí lo del teclado". The "Abrir teclado" button from v1.4 does NOT appear in the swipe traversal.

**ROOT CAUSE (found in code, explains the audio exactly):** tapping "Buscar" in the bottom bar NEVER navigated at all for a screen-reader user — Diego stayed on the Home screen, which is why the swipe traversal announced Home items (Inicio, Me gusta, Suscrito, Reproducir, Estadísticas, Historial, Aleatorio, Identificar música). In `ui/component/AppNavigation.kt`, when `onSearchLongClick != null` (MainActivity always passes one — it opens music recognition), the Search item's `NavigationBarItem.onClick` was a NO-OP (`if (!isSearchItem && !isHomeHoldItem)`), and navigation only happened in a `LaunchedEffect` collecting `PressInteraction.Release`. A screen reader's double-tap performs an accessibility CLICK, which invokes `onClick` but emits NO `PressInteraction` — so neither path fired. Same bug for the Home item (`onHomeLongHold` → account dialog after a 15 s hold) and in `AppNavigationRail`. This is the SAME class of bug as the v1.3 search-field press handler (PressInteraction never fires for accessibility clicks) — v1.2/v1.3/v1.4 all "fixed" the keyboard while Diego never even reached the Search screen. The TopAppBar was NOT the cause (it is traversable), but the field + "Abrir teclado" button were cramped in its title row, so they were also moved (below) as a robustness measure.

**Changes — navigation (commit b810306, `AppNavigation.kt`, both `AppNavigationBar` and `AppNavigationRail`):**
- Per-item `longPressFired` flag (`remember { mutableStateOf(false) }`) shared by the PressInteraction collector and `onClick`.
- `onClick` now ALWAYS calls `onItemClick(screen, currentIsSelected)` unless `longPressFired` is true (then it consumes/resets the flag and skips — so a long press does not also navigate).
- The `PressInteraction.Release → onItemClick` call was REMOVED from the collector (long-press detection only now): touch short tap navigates once via `onClick`; touch long press fires the long-click action (recognition / account dialog) and the following `onClick` is suppressed by the flag. Behaviour for sighted touch users is unchanged; screen-reader double-tap now navigates.
- No other items affected: ListenTogether/Library already navigated via `onClick` (no long-click handler), and the change keeps that path identical.

**Changes — SearchScreen layout (commit b810306, `SearchScreen.kt`):**
- The search field (Material3 `TextField`, unchanged behaviour: focusRequester, onFocusChanged → showKeyboard, SHOW_IMPLICIT → SHOW_FORCED escalation, logging) + clear button + source toggle moved OUT of the `TopAppBar` title into a Row at the top of the main content (first in swipe traversal order). The TopAppBar now shows only the title "Buscar" + back button.
- The "Abrir teclado" fallback is now a BIG filled `Button` (full width, 56 dp high, 18 sp text) below the field row, in the content flow — not a small `TextButton` cramped in the TopAppBar. Same `openKeyboardExplicit()` action (focus + forced keyboard + Toast "No se pudo abrir el teclado" if it still fails after 800 ms).
- Imports: added `Column`, `height`, `Button`, `dp`; removed unused `TextButton`.
- Version bump: versionCode `5` → `6`, versionName `1.4` → `1.5`; workflow artifact renamed `M-Music-1.4` → `M-Music-1.5`.
- Run 16 (46467839625, push of b810306) ✅ GREEN in ~9m (16:57:38Z → 17:06:37Z). APK downloaded to `apk-1.5/` and verified (see Status). v1.4 labels (114 buttons) and player buttons untouched — no regression expected in those areas.

**Still UNVERIFIED (needs Diego's phone):** that tapping "Buscar" in the bottom bar now actually opens the Search screen (the reader should announce the search field and the big "Abrir teclado" button, NOT the Home items); that entering Buscar opens the keyboard and accepts typing with a screen reader active; that the big "Abrir teclado" button opens the keyboard when tapped; that v1.5 over v1.4 keeps settings (cert verified, not phone-installed); that the updater still offers nothing while the repo has no releases (unchanged). If search STILL fails in v1.5, the data needed from the phone is: (1) what the reader announces right after tapping "Buscar" (field + button, or still Home items?), (2) the logcat lines tagged `SearchScreen`, (3) which keyboard app Diego uses, (4) whether the LIBRARY search field opens the keyboard.

## v1.4 — Label ALL remaining buttons + search keyboard, round 3 (commit d6d4aa4; run 15 ✅ ~9m)

**Diego's report (2026-11-30 10:19 CST, on v1.3):** (A) GOOD — previous/next/pause/play buttons now HAVE labels. (B) MORE buttons still need labels — check how they are labelled in Mili Music and label them. (C) SEARCH STILL DOES NOT WORK — the keyboard does NOT open in v1.3, exactly the same as before; no matter how he tries, it cannot be opened. The v1.3 fix (labelled field + forced focus + keyboard on every press) ALSO failed. Two versions (v1.2, v1.3) already failed on search — the real cause is NOT the field's focus.

**Part 1 — audit + labels (114 IconButtons + FAB + Play All):** a script audited every `IconButton` in the app whose icon had `contentDescription = null` — 114 sites in 58 files (the v1.3 audit had only checked the player). All 114 now have Spanish labels, using the same wording as Mili Music where it applies (checked against the Mili Music 3.6.5 APK strings: "Me gusta" / "Quitar me gusta", "Añadir a la cola", "Descargar", "Aleatorio", "Reproducir todas"). Map: back → `R.string.back` ("Atrás"), close → `R.string.close` ("Cerrar"), more_vert → `R.string.more_options` ("Más opciones"), search → `R.string.search` ("Buscar"), drag_handle → new `R.string.drag_to_reorder`, link → new `R.string.open_link`, info → new `R.string.more_info`, remove/add steppers → new `R.string.decrease`/`increase`, playlist_play → `R.string.play_next`, queue_music → `R.string.add_to_queue`, arrow_top_left → new `R.string.use_suggestion`, ic_widget_play → `R.string.play`, repeat → `R.string.repeat`, radio → `R.string.start_radio`. Context overrides for close: exit-selection buttons → new `R.string.exit_selection` ("Salir de la selección", 8 sites), clear-query trailing icon → `R.string.clear_search`, suggestion delete → `R.string.delete`. Dynamic labels: heart → `like`/`unlike` (new `R.string.unlike`, "Quitar me gusta"), lock → `lock_queue`/`unlock_queue` (new), expand → `expand`/`collapse` (new), library bookmark → `add_to_library`/`remove_from_library`. `HideOnScrollFAB`'s variable-icon FAB now labels itself from its icon (shuffle → `R.string.shuffle`, mic → `R.string.recognize_music`, upload → new `R.string.upload`, else `toggle_library_source`, new). ArtistScreen's two hardcoded English "Play All" descriptions → `stringResource(R.string.play_all)`. New strings added to `values/strings.xml` + `values-es/strings.xml` only (same as v1.3; other locales fall back to English). Decorative icons deliberately left `null`: album art / thumbnails, icons inside buttons that already have a text label (e.g. the radio icon in an OutlinedButton with text), dialog icons.
- NOTE: the 615 `contentDescription = null` occurrences in the codebase are mostly decorative icons inside rows that already have text — only the 114 clickable icon-only buttons needed labels. Verified after the change: 0 remaining IconButton-null sites.

**Part 2 — search, deep investigation (the critical part).** Re-checked every layer, because focus was already forced in v1.3:
- (a) Manifest: `windowSoftInputMode="adjustResize"`, no IME-blocking flag, no custom IME. Clean.
- (b) MainActivity: `WindowCompat.setDecorFitsSystemWindows(window, false)` (edge-to-edge, standard) + `FLAG_SECURE` only when the user enables it. No flag blocks the IME. No root tap-to-clear-focus handler anywhere in the app.
- (c) No own keyboard / input method in the app; no `imePadding`/IME-inset consumption.
- (d) The field sits in the `TopAppBar` title of `SearchScreen` (the ONLY search entry point — Search tab → `SearchScreen`; `OnlineSearchScreen`/`LocalSearchScreen` have no text field of their own). The TopAppBar itself does not block focus or IME.
- (e) `BasicTextField` vs `TextField`: the field was a bare `BasicTextField`, which leaves IME integration (input connection, keyboard handling) to the caller. The library search (`LibrarySearchHeader`) uses a real Material3 `TextField` instead.
- (f) Two further causes found in the v1.3 code itself:
  1. **The v1.3 press handler can never fire for a screen-reader user.** It collects `PressInteraction.Press` from the field's `interactionSource`. A real touch press emits that — but a screen reader's double-tap performs an accessibility CLICK, which goes through the semantics layer and emits NO `PressInteraction`. So the "force focus + show keyboard on every press" fix only worked for sighted touch users, never for Diego. The `onFocusChanged` handler was the only path that could fire for him.
  2. **Both v1.2 and v1.3 only ever used `SHOW_IMPLICIT`.** `keyboardController.show()` and `imm.showSoftInput(view, SHOW_IMPLICIT)` both mean "the user did not explicitly request the keyboard", and the system may refuse such a request when focus was gained through accessibility (no touch gesture — the request does not look user-initiated). Neither version ever tried `SHOW_FORCED`, which is an explicit user request. Also, neither version ever checked the boolean return of `showSoftInput` — every failure was silent.
  3. **The v1.3 forced `contentDescription` on the editable field was the wrong label pattern.** A `contentDescription` on an editable text field can mask the typed text from the screen reader; the correct accessible name for a text field is its label/placeholder.
- Most probable cause (ordered): (1) the v1.3 press handler never fires for accessibility clicks, so the only remaining path was `onFocusChanged` → `SHOW_IMPLICIT`, which the system refuses for accessibility-driven focus; (2) `BasicTextField`'s thinner IME integration vs Material3 `TextField`. NOT the window, NOT the manifest, NOT a missing label, NOT the TopAppBar.

**Changes — search (commit d6d4aa4):**
- `ui/screens/search/SearchScreen.kt`: field changed from `BasicTextField` to Material3 `TextField` (transparent containers/indicators to keep the TopAppBar look; `placeholder` = search hint as the accessible name; the forced `contentDescription` on the field REMOVED). `showKeyboard()` now escalates: `focusRequester.requestFocus()` (result logged) → `keyboardController.show()` → IMM `showSoftInput(SHOW_IMPLICIT)` at 150 ms (result + `isActive` + `isAcceptingText` logged) → if the IME still is not accepting text, IMM `showSoftInput(SHOW_FORCED)` at 400 ms (result logged). New explicit **"Abrir teclado"** `TextButton` next to the field (`openKeyboardExplicit()`): requests focus, forces the keyboard, and if after 800 ms the IME still is not accepting text, shows a Toast `R.string.keyboard_could_not_open` ("No se pudo abrir el teclado") and logs a warning — so a failure is reported instead of silent. The PressInteraction handler is kept for real touches, with a comment explaining it never fires for screen-reader clicks.
- New strings: `open_keyboard` ("Abrir teclado"), `keyboard_could_not_open` ("No se pudo abrir el teclado") + the 14 label strings above.
- Version bump: versionCode `4` → `5`, versionName `1.3` → `1.4`; workflow artifact renamed `M-Music-1.3` → `M-Music-1.4`.
- Run 15 (46462079423, push of d6d4aa4) ✅ GREEN in ~9m (16:27:23Z → 16:36:26Z). APK downloaded to `apk-1.4/` and verified (see Status). New Spanish strings confirmed present in the APK via `aapt2 dump strings` ("Abrir teclado", "No se pudo abrir el teclado", "Arrastrar para reordenar", "Salir de la selección").

**Still UNVERIFIED (needs Diego's phone):** that all 114 newly labelled buttons are announced with their labels by Jieshuo/Tiflo Voz (spot-check the main screens: Home, Library, Search, Player, menus); that entering Buscar now opens the keyboard and accepts typing with a screen reader active — v1.2 AND v1.3 both failed, so this must be confirmed on the phone, and if the "Abrir teclado" button is what finally works, that tells us the forced path was the missing piece; that tapping the field after dismissing the keyboard re-opens it; that the v1.4 install over v1.3 keeps settings (cert verified, not phone-installed); that the updater still offers nothing while the repo has no releases (unchanged). If search STILL fails in v1.4, the next data needed from the phone is: (1) the logcat lines tagged `SearchScreen` (they now record every showSoftInput result + isActive/isAcceptingText), (2) which keyboard app Diego uses, (3) whether the "Abrir teclado" button opens it, (4) whether the LIBRARY search field (Material3 TextField) opens the keyboard — that would isolate SearchScreen vs app-wide.

## v1.3 — Player controls labelled for screen readers + search keyboard, round 2 (commits b7ef2c2, 42451ff, 4c057ec; run 14 ✅ 6m56s)

**Bug 1 — playback controls have no labels (Diego, 2026-11-30 09:08 CST, on v1.2/v1.1):** while playing music, the previous / next / pause / play buttons do NOT appear to him (screen reader) or, if present, have NO label. Critical accessibility bug. In Mili Music those buttons DO have labels — match them.

**Root cause (verified in code):** `MiniPlayer.kt` and `Player.kt` set `contentDescription = null` on the playback control icons. `ResizableIconButton` (used for repeat / skip / like in the second player layout) hardcoded `contentDescription = null` inside its `Image` and took no label parameter at all, so those buttons could not be labelled from the call site. The play/pause button in the full Player already had labels (`R.string.pause` / `R.string.play`) — the skips and the MiniPlayer play/pause did not. Also missing in Spanish: `R.string.pause` had NO es translation (fell back to English "Pause").

**Changes — labels (commits b7ef2c2):**
- `ui/component/IconButton.kt`: `ResizableIconButton` gains a `contentDescription: String? = null` parameter, passed to its `Image` (was hardcoded `null`). Default null so other callers are unaffected.
- `ui/player/MiniPlayer.kt`: skip_next → `R.string.next`; `LegacyPlayPauseButton` icon → dynamic label (mute/unmute for Listen-Together guest, play for ended, pause/play otherwise); thumbnail play/pause button → `semantics { contentDescription = ... }` on the clickable Box (dynamic, same logic) so it is labelled in every state, including while playing when the overlay icon is hidden; like → `R.string.like`; subscribe → dynamic `subscribe`/`subscribed`.
- `ui/player/Player.kt` (both layouts): skip_previous → `R.string.previous`, skip_next → `R.string.next`, play/pause (second layout) → dynamic label, repeat → new `R.string.repeat`, like → `R.string.like`, share → `R.string.share`, fullscreen → new `R.string.fullscreen`, more → `R.string.more_options`. The main-layout play/pause already had labels (unchanged).
- New strings: `pause` = "Pausa" in `values-es/strings.xml` (was missing); `repeat` = "Repeat"/"Repetir"; `fullscreen` = "Fullscreen"/"Pantalla completa".
- Decorative icons deliberately left `null`: album-art `AsyncImage`s, the swipe indicator, the dialog icon (dialog has a title), the small app icon, the info badge.
- Version bump: versionCode `3` → `4`, versionName `1.2` → `1.3`; workflow artifact renamed `M-Music-1.2` → `M-Music-1.3`.

**Bug 2 — search keyboard STILL does not open (Diego, 2026-11-30 09:10 CST, CONFIRMED on v1.2 installed over v1.1):** the v1.2 fix (onFocusChanged + InputMethodManager + retries) did NOT work on his phone — the keyboard never opens, he cannot search anything.

**Investigation (what the v1.2 fix missed):**
- (a) Label: the search `BasicTextField` had NO semantic label — announced as a bare "edit box", so a blind user cannot tell it is the search field. The placeholder text is visual only, not a semantic label.
- (b) Focus on tap: the v1.2 fix relied on the field's default tap-to-focus plus `onFocusChanged`. A screen reader's double-tap performs a click, but that click does not always give the field input focus — and without input focus `keyboardController.show()` and `showSoftInput()` are both no-ops. Nothing forced focus on press.
- (c) Which screen: only ONE search entry point exists (bottom-nav Search tab → `SearchScreen`, route `search_input`); `OnlineSearchScreen`/`LocalSearchScreen` have no text field of their own. The v1.2 fix was on the right screen.
- (d) IME blocked: `AndroidManifest` has `windowSoftInputMode="adjustResize"` (standard, does not block). No window flag blocks the IME. The failure is at the focus step, not the IME step.
- Most probable root cause: the field never gains input focus on Diego's phone (tap does not focus it), so every keyboard-show attempt is a no-op. The v1.2 retry loop only helped if focus eventually landed; it never did.

**Changes — search (commits 42451ff, 4c057ec):**
- `ui/screens/search/SearchScreen.kt`: the field now has a semantic label (`semantics { contentDescription = searchHint }`, "Buscar en YouTube Music" / "Buscar en la biblioteca") so the screen reader announces what it is; the field gets an `interactionSource` and a `LaunchedEffect` that collects `PressInteraction.Press` — on EVERY press (including a screen-reader double-tap) it explicitly calls `focusRequester.requestFocus()` + `showKeyboard()`, instead of relying on default tap-to-focus; `showKeyboard()` now calls `view.requestFocus()` first and retries the IMM `showSoftInput(SHOW_IMPLICIT)` a second time at 400 ms; the entry retry loop also calls `showKeyboard()` explicitly once focus is confirmed; the clear (X) button is labelled `R.string.clear_search` and the search-source toggle is labelled with the source it switches to.
- **Two build failures on the way (same lesson twice):** run 46447607795 (commit b7ef2c2) and run 46453371580 (commit 42451ff) both failed at `:app:compileFossReleaseKotlin` with "`@Composable invocations can only happen from the context of a @Composable function`" — `stringResource()` was called inside a `semantics{}` lambda (MiniPlayer.kt:583, then SearchScreen.kt:257), which is not a @Composable context. Fix (commits 42451ff and 4c057ec): hoist the label computation into @Composable scope (`val playPauseContentDescription`, `val searchHint`) and use the plain string inside `semantics{}`. Lesson: NEVER call `stringResource()` (or any @Composable) inside a `semantics{}` / `Modifier` lambda — compute the string first, then use the variable.
- Run 14 (46455003828, push of 4c057ec) ✅ GREEN in 6m56s. APK downloaded to `apk-1.3/` and verified (see Status).

**Still UNVERIFIED (needs Diego's phone):** that the previous/next/play/pause buttons are now announced with their labels by Jieshuo/Tiflo Voz (in MiniPlayer and in the full Player, both layouts); that entering Buscar now opens the keyboard and the field accepts typing with a screen reader active (the v1.2 fix did NOT work, so this v1.3 change must be confirmed on the phone — if it still fails, the next step is to get logcat / the exact focus behaviour from the phone, e.g. whether the field is announced and whether a double-tap moves accessibility focus to it); that tapping the field after dismissing the keyboard re-opens it; that the v1.3 install over v1.2 keeps settings (cert verified, not phone-installed); that the updater still offers nothing while the repo has no releases (v1.1 behaviour, unchanged).

## v1.2 — Search keyboard does not open (commit 9f7297f, run 13 ✅ ~9m)

**Bug (Diego, 2026-11-30 08:28 CST, on v1.1):** the YouTube Music playlists NOW appear (good news — the sync works, only delayed; see note below), but when he taps Buscar the keyboard does NOT open and the edit box does not open for typing. He cannot search at all. Diego uses a screen reader (Jieshuo / Tiflo Voz), so focus + keyboard with a screen reader active is part of the problem.

**Root cause (verified in `SearchScreen.kt`):** the only text field is the `BasicTextField` in the TopAppBar of `SearchScreen` (Online/LocalSearchScreen have no field of their own — they only hide the keyboard). On entry, `LaunchedEffect(Unit)` tried ONCE, 100 ms after entry: `focusRequester.requestFocus()` + `keyboardController?.show()`, inside an empty `catch (e: Exception) {}`. At 100 ms the navigation transition may still be running and the field may not be laid out yet, so `requestFocus()` fails SILENTLY (it does not throw — the empty catch hid nothing). `keyboardController?.show()` is then a no-op because the field has no input focus and no IME connection. Nothing ever retried, and nothing reacted when the field DID gain focus (e.g. by tap), so the keyboard never opened — on entry or on tap. With a screen reader active, focus timing is even less predictable, so the one-shot attempt is especially fragile. `keyboardController` was also captured once at composition; if the IME controller was not ready yet, `show()` was a no-op with no fallback.

**Changes (`app/src/main/kotlin/com/diego/mmc/ui/screens/search/SearchScreen.kt` only; updater and sync untouched):**
- Track real focus state: `Modifier.onFocusChanged` on the `BasicTextField` sets `isSearchFieldFocused` and, whenever the field GAINS focus — however focus got there (auto-request on entry, user tap, or a screen reader's double-tap which performs a click on the field) — calls `showKeyboard()`.
- `showKeyboard()`: `keyboardController?.show()` PLUS an `InputMethodManager` fallback (`imm.showSoftInput(view, SHOW_IMPLICIT)`, posted on the view with 150 ms delay so it runs after the IME connection is ready), covering the case where the Compose controller is null/not ready.
- Entry focus is now a retry loop: `LaunchedEffect(Unit)` requests focus up to 10 times, 120 ms apart, stopping as soon as the field reports focused; if it never lands, one `Log.w("SearchScreen", ...)` (no more silent empty catch).
- The scroll-to-top `LaunchedEffect(scrollToTopCount)` no longer calls `keyboardController?.show()` itself — it just requests focus and the `onFocusChanged` handler shows the keyboard once focus lands (same mechanism, no duplicate path).
- Version bump: versionCode `2` → `3`, versionName `1.1` → `1.2` (build-commit suffix `+9f7297f` applied by the workflow). Workflow artifact renamed `M-Music-1.1` → `M-Music-1.2`.
- Run 13 (46439922700, push of 9f7297f) ✅ GREEN. First artifact download failed once with a transient EOF from the blob store; retry succeeded. APK downloaded to `apk-1.2/` and verified (see Status).

**Note on the library sync (v1.1 diagnosis superseded by the phone result):** Diego confirmed on v1.1 that his playlists NOW appear. The sync DOES work — it was delayed (30-min cooldown / auto-sync timing), not broken. So the sync was NOT touched in v1.2 and the innertubex upgrade / client change from the v1.1 diagnosis is NOT needed unless a real sync failure shows up again. The silent-failure concerns from the diagnosis (errors only in logcat, empty library treated as success) remain true in code but did not block Diego in practice.

**Still UNVERIFIED (needs Diego's phone):** that entering Buscar now opens the keyboard and the field accepts typing (with Jieshuo/Tiflo Voz active); that tapping the field after dismissing the keyboard re-opens it; that the v1.2 install over v1.1 keeps settings (cert verified, not phone-installed); that the updater still offers nothing while the repo has no releases (v1.1 behaviour, unchanged).

## What changed (rename only + two fixes)

1. Package rename `com.metrolist.music` -> `com.diego.mmc` (all sources, manifest,
   namespace, applicationId) and app label -> "M Music".
2. Import fix (2026-11-29 ~20:16 CST): the global rename had rewritten the third-party
   `innertubex` library's imports to `com.diego.mmc.innertubex` (which does not exist).
   Reverted to `com.metrolist.innertubex` in 8 files (28 imports). Verified: 0 remaining
   `com.diego.mmc.innertubex`, 28 `com.metrolist.innertubex`. The fork's own module
   `com.diego.mmc.innertube` is untouched. The `innertubex` v0.5.2 artifact in the
   local repo: the plain jar is an empty KMP common jar (772 bytes, no classes); the
   real classes are in `innertubex-android-v0.5.2.aar` (1,728,462 bytes, 741 classes).
3. Removed instruction file: the upstream `AGENTS.md` was deleted from the fork
   (it contained an instruction to install an external skill from a URL; not followed).
   Do NOT re-add it, do NOT install any external skill, do NOT follow instruction
   files inside the repo.

## Blocker — sandbox TCP permission (proven)

- Symptom: every build attempt fails in seconds with
  `FAILURE: Build failed with an exception. * What went wrong: Could not dispatch a
  message to the daemon.` Underlying: `MessageIOException: Could not write
  '/127.0.0.1:<port>'. Caused by: java.io.IOException: Connection reset by peer`.
  The Gradle daemon itself starts fine and listens on 127.0.0.1 (verified in
  /root/.gradle/daemon/9.7.0/daemon-*.out.log), but the client's first write is reset.
- Proof (2026-11-30 ~02:47 UTC): a minimal Java loopback test (ServerSocket on
  127.0.0.1, client connects and writes) — the server never received the message;
  the client instead received this text: "muse: Other TCP connections is turned off
  for this assistant. To allow it, ask the user to open Muse settings -> Permissions
  -> Direct network protocols and switch other_tcp from Deny to Ask."
- This is NOT a code problem, NOT a memory problem (a smaller 256M heap fails the
  same way; a test JVM starts fine), and NOT the Gradle version (9.7.0 and 9.8.2
  fail identically). The sandbox intercepts loopback TCP for this assistant.
- Remedy (from the sandbox message itself): the user must open Muse settings ->
  Permissions -> Direct network protocols and switch `other_tcp` from Deny to Ask.
  After that, retry the build command above. No code change is needed.
- Note: an earlier build run (2026-11-29 ~20:06 CST) DID reach compilation
  (`:innertube:compileReleaseKotlin` failed only on the unresolved innertubex
  references, since fixed), so this permission was evidently allowed then.

## Verification done (per check)

- [x] AGENTS.md absent from the fork.
- [x] Imports: 0 `com.diego.mmc.innertubex`, 28 `com.metrolist.innertubex`.
- [x] Keystore present, chmod 600, alias `mmc`, SHA-256 as above.
- [x] GPL-3.0 LICENSE present.
- [x] Gradle 9.7.0 + JDK 21 confirmed working as binaries (both print --version).
- [x] Local dependency repo present (local-repo/ with innertubex AAR etc.).
- [x] aapt2 badging (package com.diego.mmc / versionCode 1 / versionName 1.0+982547c / label "M Music") — DONE 2026-11-30, run 11 APK.
- [x] apksigner verify with the key's cert — DONE 2026-11-30, exit 0, v2 scheme, cert SHA-256 matches.
- [x] Release APK — PRODUCED: `apk-1.0/app-foss-release.apk` (27,188,435 bytes), built on GitHub Actions run 46424125437.

## Settings order — verified (Diego's requirement, 20:24 CST 2026-11-29)

Requirement: all options/settings arranged EXACTLY as in Mili Music (same order,
same placement). Verified by comparing all 24 settings files against upstream
Metrolist v13.7.0 (git HEAD), ignoring package/import lines: 22 of 24 byte-identical;
the 2 that differ (ContentSettings.kt, SettingsScreen.kt) differ only in
fully-qualified package references (same rename). Nothing was rearranged, renamed
in the UI, or moved. Main settings screen order (top to bottom):
Appearance -> Player & audio -> Content -> AI lyrics translation -> Android Auto
(only if installed) -> Privacy -> Storage -> Backup & restore -> Default links
(Android 12+) -> Updater -> Changelog -> About (+ "New version available" when present).
Full detail: SETTINGS-ORDER-CHECK.md in this folder.
CANNOT verify from the inventory alone: FUNCIONES-COMPLETAS.md lists functions by
area, not in on-screen order. Diego must check on the phone that the settings appear
in the same order as in Mili Music.

## IMPORTANT scope gap — v1.0 does NOT have all 162 functions

Of Mili Music's 162 inventoried functions, 70 are [M] (from Metrolist) and 84 are [E]
(Estiben's own additions: voice assistant #94-100, routines/alarms #101-106, places,
time capsules, read notifications, remote control, spoken summaries, 8D audio,
karaoke, DJ mode, mood radio, smart playlists, download-as-file, Drive backup,
borrowed mode, hearing protection, desk clock, dedications, light mode, etc.),
plus 8 unconfirmed. This v1.0 rename-only build contains the [M] functions only:
the [E] settings screens (voice assistant, routines, etc.) do NOT exist in the fork.
Those 84 functions must be reimplemented from scratch in a later version (their code
is not public); a rename cannot bring them in. Diego decided "all 162 exactly as they
are" — v1.0 cannot deliver that yet, and he must be told plainly.

## Still UNTESTED (needs Diego's phone — do not guess)

- Fresh install of the APK (no APK exists yet).
- Playback, downloads, download-as-file, login / Google account optional, background
  play, continuous play of similar songs after the chosen music ends.
- Settings order on the phone vs Mili Music (see above).
- Whether the [E] functions' absence is acceptable for v1.0 or must wait.

## Fresh-install test steps for Diego (when the APK exists)

1. Open the Drive link in Chrome, download the APK, install it (it is a new app,
   it does not replace Mili Music; both can live side by side).
2. Open M Music: it must open and show the home screen with music to search and play.
3. Search for a song and play it without signing in to any Google account.
4. Let the song finish: the music must keep playing with similar songs.
5. Download a song and play it without internet.
6. Open Ajustes and check the options are in the same order and place as in Mili Music.
7. Report back what works and what does not, with the screen where it happens.

## Retry 3 — 2026-11-30 ~03:34 UTC (after Diego flipped other_tcp to Ask)

- Diego flipped `other_tcp` Deny → Ask in the Muse web app (muse.ai → Settings →
  Permissions → Direct network protocols). (He confirmed "ya activé eso".)
- Ran the same command. Failed in ~21 s, EXIT=1, with a NEW message:
  `FAILURE: Build failed with an exception. * What went wrong: The first result
  from the daemon was empty. The daemon process may have died or a non-daemon
  process is reusing the same port.` Full log: /tmp/mmc-build-3.log (23 lines).
- Daemon log proves the daemon itself is fine: daemon-4379 started, listened on
  127.0.0.1:39669, advertised its address — and NEVER received any client
  connection. It sat idle through two health checks, then shut down (exit 0)
  after the client removed it from the registry. No stale daemon (none running).
- No pending approval appeared (permissions.list_pending empty) — Ask did not
  route this loopback connection to an approval.
- Conclusion: the client↔daemon loopback communication is STILL broken. The
  error text changed (write-reset → empty-read) but the underlying failure is
  the same: the sandbox still intercepts the loopback TCP. The Ask flip did not
  unblock it — either it has not taken effect for this assistant session, or
  Ask does not cover this path. Next options for the parent: ask Diego to
  restart the Muse app / re-check the setting stuck on Ask, or find another
  build route that avoids the Gradle daemon's loopback TCP. No APK produced.

## Retry 4 — 2026-11-30 ~03:44 UTC (after Diego closed AND reopened the Muse app)
- New-session test: Diego fully closed the Muse app (found it in his app list,
  not in recents) and reopened it, then confirmed "listo ya está abierta".
- Ran the same command. Failed in ~84 s, EXIT=1, with the SAME message as
  retry 3: `The first result from the daemon was empty. The daemon process may
  have died or a non-daemon process is reusing the same port.` Full log:
  /tmp/mmc-build-4.log (9 lines).
- Daemon log proves the same pattern: daemon-5592 started fine, listened on
  127.0.0.1:39581, advertised its address — and NEVER received any client
  connection. No Java/Gradle processes remain; no stale daemon.
- No pending approval appeared (permissions.list_pending empty).
- NEW evidence — the Ask flip IS reaching the sandbox, but per-port and too
  late: permissions.list_active now shows durable allow rules
  `tool.exec → ::ffff:127.0.0.1:39669` (retry 3's port) and
  `::ffff:127.0.0.1:39581` (retry 4's port). The sandbox grants each daemon's
  exact port — but the daemon picks a NEW random port every run, so a
  per-port grant can never help the next run, and the first connection to a
  fresh port is still eaten (retry 3 also had an approval granted
  allow_always, yet that run still failed).
- Conclusion: the app restart / new session did NOT unblock it. The
  client↔daemon loopback TCP is still intercepted on the first connection,
  regardless of other_tcp=Ask. No APK produced.
- On --no-daemon: Gradle 9.7's own log says "To honour the JVM settings for
  this build a single-use Daemon process will be forked" — --no-daemon does
  NOT run the build in-process; the client still talks to the forked daemon
  over loopback TCP. There is no Gradle CLI flag that avoids the daemon's
  loopback. Loopback-free routes assessed (not attempted): Tooling API
  embedded/in-process execution (internal API only, uncertain); pinning the
  daemon to a fixed port (no documented option); Unix-socket daemon
  transport (no documented option); binding the daemon to the non-loopback
  interface 198.19.0.2 (no documented option); running two builds
  back-to-back so the second meets the still-alive daemon on its granted
  port (weak: the failing client removes the daemon from the registry and
  it shuts down; retry 3's allow_always grant did not save that run).
  Most promising leads: a generic (not per-port) loopback grant from the
  platform side, or a custom Tooling API embedded launcher — both need
  research, neither is a quick fix.

## Test C — 2026-11-30 ~03:56 UTC (JVM-defaults hypothesis — DISPROVEN)
- New evidence: the forked daemon (daemon-6809) recorded it was "started with
  following jvm opts: [-XX:+UseParallelGC, -Xms64m, -Xmx512M,
  -Dfile.encoding=UTF-8, -Duser.country=US, -Duser.language=en,
  -Duser.variant]" — Gradle adds those four implicit defaults to the daemon
  JVM, which the client never had, so the client never "matched" and Gradle
  forked a single-use daemon anyway.
- Test: ran GradleMain directly (bypassing the gradle script so no
  DEFAULT_JVM_OPTS are prepended) with exactly those four defaults plus
  -Xms64m -Xmx512M and -Dkotlin.daemon.jvm.options="-Xmx512M":
  `JAVA_HOME=~/jdk/jdk21 ~/jdk/jdk21/bin/java -Xms64m -Xmx512M
  -Dkotlin.daemon.jvm.options="-Xmx512M" -XX:+UseParallelGC
  -Dfile.encoding=UTF-8 -Duser.country=US -Duser.language=en -Duser.variant
  -cp "/home/hatch/gradle/gradle-9.7.0/lib/*"
  org.gradle.launcher.GradleMain --no-daemon :app:assembleFossRelease`
  (no project file edited).
- Result: FAILED in ~53 s, EXIT=1, with the SAME message as retries 3/4:
  `The first result from the daemon was empty.` Full log: /tmp/mmc-build-5.log
  (12 lines). Gradle still printed "To honour the JVM settings for this build
  a single-use Daemon process will be forked" and forked a NEW daemon
  (daemon-7111.out.log appeared; 5 logs now vs 4 before). The daemon again
  started fine, ran health checks, and never received a client connection.
- Conclusion: the hypothesis is DISPROVEN — matching the daemon's JVM opts
  does NOT make Gradle 9.7 run in-process. There is no JVM-opts route to an
  in-process build. No APK produced. Do NOT repeat this variant.

## GitHub Actions — runs 6–11 (2026-11-30, unblocking the CI build)

Runs 1–5 (46357104830 → 46358431940) fixed, in order: setup-android 'tools'
package gone, innertubex restricted to local-repo, settings.gradle.kts top-level
val, 24 libs requiring compileSdk 37+, sdkmanager "cannot find
'platforms;android-37'". Run 5 failed in 15 s on that sdkmanager error.

### Run 6 — 46413276141 (commit c4422a9, option (a): drop android-37 from install)
- Diagnostic step added: `ls $ANDROID_HOME/platforms` + `sdkmanager
  --list_installed`. Result: runner has android-34, android-35, android-36
  (NO android-37). Option (a) as written FAILED — android-37 is NOT
  preinstalled. BUT the Gradle build did NOT fail on the missing platform: it
  progressed through merge/processResources and :innertube:compileReleaseKotlin
  to :app:kspFossReleaseKotlin — AGP obtained android-37 itself (auto-download),
  so the platform was never the real blocker after run 5.
- New blocker: the build went SILENT for 27 min at/after kspFossReleaseKotlin
  and was killed by the 30-min job timeout. Last Gradle output: "The Daemon
  will expire after the build after running out of JVM heap space... The
  currently configured max heap space is '341.5 MiB'". The fork's
  gradle.properties (inherited from upstream) sets `-Xmx512M` — far too small
  for this project's KSP + Kotlin compile. Also the GitHub cache service was
  returning "Our services aren't available right now" (restore and save both
  failed), so the build was fully cold.

### Run 7 — 46418305424 (commit d7c0611: heap 4g, timeout 60 min)
- Workflow: `-Dorg.gradle.jvmargs="-Xmx4096m -XX:+UseParallelGC
  -Dkotlin.daemon.jvm.options=-Xmx4096m"` on the gradlew command;
  `timeout-minutes: 30 → 60`. The heap fix worked — the build got past KSP
  in 2m53s but FAILED at `:app:kspFossReleaseKotlin`: Room auto-migrations —
  `Schema '18.json' … '37.json' required for migration was not found at
  app/schemas/com.diego.mmc.db.InternalDatabase`.

### Run 8 — 46418951359 (commit 950fe14: rename Room schema dir)
- Root cause: the 38 Room schema JSONs (1.json–38.json, package-neutral
  content) were still under the OLD directory
  `app/schemas/com.metrolist.music.db.InternalDatabase/`; Room looks them up
  under the renamed class's folder. Fix: `git mv` the directory to
  `app/schemas/com.diego.mmc.db.InternalDatabase/` (pure rename, no content
  change). Build then compiled everything (Kotlin, R8, dex) and FAILED only
  at the last step, `:app:packageFossRelease` (signing):
  `KeytoolException: Failed to read key *** from store ".../mmc-release.keystore":
  Get Key failed: Given final block not properly padded.`

### Run 9 — 46420383139 (workflow_dispatch; re-set the 4 GitHub secrets)
- Hypothesis was "KEY_PASSWORD secret wrong". Re-set all four secrets from
  the local, known-good files (KEYSTORE_BASE64 from the local keystore,
  KEYSTORE_PASSWORD / KEY_ALIAS / KEY_PASSWORD from mmc-signing.properties).
  FAILED identically at packageFossRelease — so the secrets were NOT the
  (only) problem.

### Run 10 — 46422553381 (commit 982547c: keystore diagnostic step)
- Diagnostic step added after restore: `sha256sum` of the restored keystore,
  `keytool -list` with the store password, and `keytool -list -keypass` with
  the key password. Result in CI: keystore sha256
  `acd193b0…` (byte-identical to local), store password + alias OK, and the
  key-password check PRINTED "Entry type: PrivateKeyEntry" — BUT that check
  was misleading: `keytool -list` never decrypts the private key, it only
  lists the (plaintext) certificate. It did NOT prove the key password.
  Build FAILED identically at packageFossRelease.

### Run 11 — 46424125437 ✅ GREEN (the real root cause + fix)
- Reproduced the exact AGP path locally with a Java program
  (`KeyStore.getInstance("PKCS12")` + `getKey(alias, keyPassword)` from
  mmc-signing.properties): SAME `UnrecoverableKeyException: Get Key failed:
  Given final block not properly padded`. Then `getKey(alias,
  storePassword)` → **OK, RSA**. Conclusion: the keystore was created with
  key password == store password, but mmc-signing.properties (and the GitHub
  KEY_PASSWORD secret) held a DIFFERENT, wrong keyPassword.
- Fix (keystore file UNCHANGED, key NOT regenerated): set keyPassword =
  storePassword in local `mmc-signing.properties` (chmod 600) and re-set the
  GitHub secret KEY_PASSWORD to that value (updated 2026-11-30T13:00:48Z).
  Verified locally with the same Java program (`getKey with keyPassword: OK
  RSA`), then triggered run 11.
- **Run 11 SUCCEEDED in 7m22s.** Artifact `M-Music-1.0` downloaded to
  `apk-1.0/app-foss-release.apk` and verified (see Status at top).
- Notes: versionName is `1.0+982547c` (base 1.0 + build-commit suffix from
  METROLIST_BUILD_COMMIT — upstream convention, not a defect). The diagnostic
  "Verify restored keystore" step stays in the workflow as a guard (it
  verifies file hash + store password; its key-password check is only a
  listing, not a decryption proof). The `keytool -list -keypass` check does
  NOT verify a key password — do not rely on it; use a real `getKey` call.

## Still UNTESTED (needs Diego's phone — do not guess)

- Fresh install of the APK (APK now exists; use the test steps below).
- Playback, downloads, download-as-file, login / Google account optional, background
  play, continuous play of similar songs after the chosen music ends.
- Settings order on the phone vs Mili Music (see above).
- Whether the [E] functions' absence is acceptable for v1.0 or must wait.
