# BUILD-LOG — M Music v1.9.1 (fix "Me gusta" no se marca)

- Fecha: 2026-11-30 (noche CST)
- Bug reportado por Diego: al dar "Me gusta" a una canción no se marcaba,
  con NINGUNA canción (v1.9).
- Versión: versionCode 11, versionName 1.9.1+&lt;commit&gt; (el sufijo lo
  pone el build con METROLIST_BUILD_COMMIT = github.sha).

## Causa (verificada en código antes de arreglar)

`MusicService.toggleLike()` (línea 2222) hacía `currentSong.first()` y si
era null el `?.let` no hacía NADA, sin error ni aviso. `currentSong` es
un flow de la base de datos:

```kotlin
currentMediaMetadata.flatMapLatest { database.song(it?.id) }
```

Si la canción NO está guardada en la biblioteca, `database.song(id)`
emite null. Además el `database.query { update(song) }` es un Room
@Update: si la fila no existe, no actualiza nada. Y el servicio NUNCA
inserta la canción en la BD al empezar a sonar (no hay insert/upsert de
SongEntity en MusicService). Por eso "no se marca". Diego dijo que pasa
con TODAS las canciones: las que prueba son de búsqueda, no guardadas.

## Arreglo (mínimo, solo MusicService.kt)

1. `toggleLike()`: si `currentSong.first()` es null, se construye la
   SongEntity desde `currentMediaMetadata.value` (o
   `player.currentMetadata`) y se inserta con me gusta mediante el helper
   `insert(metadata) { it.toggleLike(syncToYouTube = false) }` — el mismo
   patrón que ya usaba YouTubeSongMenu.kt:255. La UI lee `liked` del flow
   de la BD, así que al insertar el flow re-emite y el corazón se marca.
   El like se sigue sincronizando a YouTube (syncUtils.likeSong) y la
   canción queda guardada en la biblioteca (inLibrary), como ya hacía
   SongEntity.toggleLike. El caso episodio usa `toggleEpisodeSaveForLater`
   con la entidad construida desde los metadatos.
2. `toggleEpisodeSaveForLater()`: insert IGNORE + update, para que
   también funcione con episodios que aún no están en la biblioteca
   (el bare @Update tenía el mismo problema latente).

## UI verificada (las 3 entradas + menús)

- Player.kt ~1245: FilledIconButton onClick = playerConnection::toggleLike
- Player.kt ~1989: ResizableIconButton onClick = playerConnection::toggleLike
- MiniPlayer.kt:1131: Box .clickable { playerConnection.service.toggleLike() }
  (contentDescription "Me gusta")
- SongMenu.kt:528: ítem "Me gusta" de canciones de biblioteca
- YouTubeSongMenu.kt:255: ítem "Me gusta" de búsqueda/online (ya insertaba
  si la canción no estaba en la BD — patrón que se copió al servicio)

Ninguna entrada de UI necesitó cambio: todas disparan toggleLike con
doble-tap de lector de pantalla (onClick / clickable estándar, sin el
patrón roto de v1.5: onClick no-op + PressInteraction.Release).

Diego confirmó (30 nov 20:44 CST) que le da Me gusta en LOS 3 lugares
(reproductor grande, mini reproductor y menú de la canción) y en ninguno
se marca — confirma que la causa está en el backend compartido. Por eso
el fix cubre los 3 caminos, y se encontraron 2 del mismo tipo en menús:

- QueueMenu.kt (menú de la cola): el like insertaba la canción con
  `database.transaction {}` (ASÍNCRONO, fire-and-forget) y luego leía
  `database.song(id).firstOrNull()` — la lectura ganaba la carrera, dbSong
  era null y no se hacía nada. Fix: `database.withTransaction {}`
  (suspend: espera a que el insert termine antes de leer).
- SongMenu.kt: su like (y su rama de episodios) usaba solo `update()` —
  no-op si la canción no está en la BD. Fix: insert IGNORE + update, igual
  que en el servicio. YouTubeSongMenu.kt:255 ya lo hacía bien y no se tocó.

## Construcción

- Ruta establecida de M Music: push a GitHub (diegotoribio602-a11y/M-Music),
  GitHub Actions compila :app:assembleFossRelease con la llave de Diego
  (secrets ya configurados). Local NO compila (sandbox loopback).
- Run de Actions: 46563654442 GREEN (10m23s, commit d635054 — el fix
  completo: servicio + menús). La primera run 46563259670 (commit f6dc53c,
  solo el servicio) también salió GREEN pero NO se usa: el APK entregado
  es el de la run 46563654442.
- APK: `apk-1.9.1/app-foss-release.apk`, 27,522,373 bytes, SHA-256
  e740444939da157b9b7d5213fc140a3f75b7b33234fc1cdfe4af2c810aa03902, MD5
  b056a0c0ffc71a816b92654bc54a235f, versionCode 11, versionName
  1.9.1+d635054, misma llave (cert 61:10:12:D0:...), apksigner VERIFIED OK.
  Verificado por el agente (aapt2 + apksigner + dexdump: 97 refs a
  toggleLike).

## No tocado

Nada de v1.10 (los 9 grupos siguen pendientes para después). Solo el fix
de "Me gusta" + bump de versión + docs.
