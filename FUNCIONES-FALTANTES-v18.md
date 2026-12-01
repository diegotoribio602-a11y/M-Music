# Funciones de Mili Music que faltan en M Music — análisis para v1.8 y siguientes

**Fecha:** 30 de noviembre de 2026. Base: Mili Music 3.6.5, inventario
`~/workspace/mili-music/FUNCIONES-COMPLETAS.md` (162 funciones), comparado
con M Music v1.7 (fork de Metrolist v13.7.0 + arreglos v1.1–v1.7).

**Aviso importante:** varias funciones marcadas `[E]` en el inventario YA
existen en Metrolist v13.7.0 (la base). No hay que reimplementarlas.
El código de Mili Music es cerrado: todo lo de abajo se reimplementa
desde cero, usando Mili Music solo como referencia de QUÉ hace cada función.

## Ya existen en M Music (no hacer nada)

- #42 Importar lista desde CSV — existe (`CsvColumnMappingDialog`, `CsvImportState`).
- #47 Listas "Lo más escuchado" semanal y mensual — existe
  (`StatsViewModel`, `LP_WEEKLY_MOST` / `LP_MONTHLY_MOST`, se regeneran solas).
- #52 Descargar automáticamente lo que te gusta — existe
  (`AutoDownloadOnLikeKey`, en Ajustes del reproductor).
- #76 Restaurar la copia — existe (Respaldo y restauración en Ajustes).
- #81 Base de datos AutoEQ — existe de otra forma: búsqueda en GitHub por
  nombre de audífonos (`GitHubAutoEqSearch`), descarga el perfil bajo demanda.
- #82 Importar y exportar ecualizadores — importar existe (`importCustomProfile`); exportar a JSON e importar el JSON, EN v1.9.
- #105 Alarmas — existe (`AlarmSettings`, con lista y subida gradual).
- #126 Estadísticas — existe (pantalla Estadísticas: más escuchados).
- #20 Recomendaciones de la semana — cubierto en parte por "Descubre a diario"
  en Inicio (recomendaciones diarias, no semanales).
- #21 Artistas parecidos — probablemente cubierto por la página del artista
  de YouTube Music; confirmar en el teléfono.
- #157 Podcasts — existe la pestaña Podcasts en la Biblioteca.
- #28 Letras por sílabas para karaoke — existe (Better Lyrics, modo karaoke).

## v1.8 — PRIMER GRUPO (✅ ENTREGADO 2026-11-30, run 46494871572, APK en `apk-1.8/`)

Prioridad: lo que Diego usa a diario (reproducir, descargar, biblioteca,
listas, buscar, controles del reproductor, ajustes que toca a diario).
Detalle de la entrega en `BUILD-LOG-MMC-1.0.md`, sección v1.8.

1. #36 Carpetas para las listas — crear carpetas, meter listas en ellas,
   verlas agrupadas en Biblioteca → Listas.
2. #22 Lo que escuchabas antes — qué escuchaba en esta misma fecha
   (meses/años atrás), desde el historial del teléfono.
3. #49 Detectar canciones duplicadas — encontrar repetidas en la biblioteca
   y poder quitarlas.
4. #58 Descargar el audio de la canción que suena — como archivo, en la
   carpeta Música/M Music.
5. #60 Elegir formato y calidad del archivo — Opus o M4A, como viene del
   servidor; se guarda la elección.
6. #63 Sin recomprimir si no hace falta — el archivo se guarda tal cual
   viene (sin perder calidad). Es el comportamiento por defecto del #58.
7. #61 Descargar todo el audio de un álbum o una lista — como archivos,
   desde el menú del álbum o de la lista.
8. #71 Aviso de cuenta no oficial — aviso en la cuenta: M Music es un
   cliente no oficial; se recomienda una cuenta secundaria.
9. #72 Sesión privada — mientras está activa, lo que se escucha no entra
   al historial ni a las estadísticas.
10. #142 Letras grandes — tamaño de letra de la aplicación (100/115/130/150%).
11. #158 Compartir una canción con mensaje — compartir con un mensaje
    editable ("Escuchando en M Music").
12. #94 Asistente de música que habla — dice por voz la canción que empieza.
13. #95 Elegir el motor de voz del asistente — motor del sistema u otro.
14. #97 Probar la voz y ajustar tono y velocidad — botón de prueba.
15. #124 Resumen hablado del día — escuchar con voz cuántas canciones y
    minutos se escucharon hoy.

## v1.9 — SEGUNDO GRUPO (✅ EN CONSTRUCCIÓN 2026-11-30, ver BUILD-LOG-MMC-1.0.md)

Lo pidió Diego el 2026-11-30 13:49 CST: huella para bloquear la aplicación
y que nadie más pueda escuchar ni ver lo que escucha. Detalle de la
entrega en `BUILD-LOG-MMC-1.0.md`, sección v1.9.

1. #147 Bloquear la aplicación (huella o PIN) — BiometricPrompt con huella;
   si no hay huella registrada, el PIN del teléfono. Al abrir la app pide
   la huella antes de mostrar nada; se vuelve a bloquear al salir de la app.
   Interruptor en Ajustes → Privacidad → Seguridad (apagado por defecto).
2. #64 Pedir la huella para descargar audio — interruptor en Ajustes del
   reproductor (apagado por defecto): al descargar audio como archivo pide
   la huella primero. Cubre canción, reproductor, álbum y lista.
3. #24 Listas inteligentes con palabras normales — en Biblioteca → Listas,
   botón "Lista inteligente": se escribe p. ej. "mis 20 favoritas de Ozuna"
   o "las que más escucho" y se crea la lista con esas canciones (sin IA
   en la nube; entiende número, favoritas, más escuchadas, recientes, sin
   reproducir, descargadas, cortas, largas y "de <artista>").
4. #19 Búsqueda avanzada en la biblioteca — botón de filtros en Biblioteca →
   Canciones: artista, año, duración (corta <3 min / larga >5 min), solo
   favoritas, solo descargadas, solo sin reproducir.
5. #53 Escuchar sin conexión programado — interruptor en Ajustes del
   reproductor: una vez al día, solo con Wi-Fi, descarga las 20 canciones
   que más se escuchan (WorkManager).
6. #82 Exportar ecualizadores — en la pantalla del ecualizador, menú +:
   exportar todos los perfiles guardados a un JSON e importar un JSON
   exportado antes (se mezclan con los que ya hay).
7. #73 Respaldo automático — interruptor en Ajustes → Respaldo y
   restauración: una vez al día escribe el mismo respaldo que "Crear
   respaldo" en filesDir/auto-backups/ y guarda los últimos 5.
8. #143 Modo de baja visión — en Ajustes → Apariencia: letra mínima del
   130% y fondo negro puro (con tema oscuro). No toca los ajustes del
   usuario: solo se deriva de ellos mientras está activo.
9. #144 Modo para daltonismo — en Ajustes → Apariencia: el color del tema
   pasa a azul seguro para daltonismo (paleta Okabe-Ito, 0xFF0072B2) y el
   color dinámico de la carátula no lo cambia mientras está activo.
10. Descarga en lote de listas — NUEVA, fuera del inventario de 162
    (pedido de Diego 2026-11-30 14:12 CST): al darle a descargar en UNA
    lista se descargan automáticamente TODAS las demás listas guardadas,
    una tras otra, con el mismo mecanismo de descarga como archivos de
    v1.8 (a Música/M Music). La lista tocada va primera. Cada canción se
    descarga una sola vez por lote aunque esté en varias listas. Aviso por
    lista con su nombre (el lector de pantalla lo anuncia) y resumen al
    final. Interruptor en Ajustes del reproductor ("Descargar todas las
    listas", ACTIVADO por defecto, como lo pidió Diego) para poder
    descargar una sola lista cuando quiera. Si ya hay un lote en curso no
    se lanza otro. Limitación: si se vuelve a lanzar el lote otro día, las
    canciones se vuelven a descargar (el teléfono guarda el archivo otra
    vez con otro nombre); saltar las que ya están guardadas queda para
    v2.0, igual que seguir descargando con la app cerrada (WorkManager).
11. Descarga de álbum completo VISIBLE (pedido de Diego 2026-11-30
    14:34 CST): la descarga de TODO el álbum SÍ existía en v1.8 (en el
    menú del álbum: "Descargar" para escuchar sin internet y "Descargar
    audio como archivos"), pero el botón que abre ese menú no tenía
    nombre para el lector de pantalla y Diego no lo encontraba, así que
    solo podía descargar canción por canción. En v1.9: el botón del menú
    del álbum ahora se anuncia como "Menú del álbum", el botón de Me
    gusta como "Me gusta" / "Quitar me gusta", y hay un botón directo y
    grande "Descargar álbum completo" en la pantalla del álbum que
    descarga todas las canciones de una vez (para escuchar sin internet;
    si ya está descargado, quita la descarga; si está descargando, la
    cancela). Verificado en código: tanto "Descargar" como "Descargar
    audio como archivos" encolan TODAS las canciones del álbum, no una
    por una. También se rotularon los botones de menú y Me gusta sin
    nombre en las pantallas de lista (local y en línea).
12. #98 Anunciar por voz lo que pasa (pedido de Diego 2026-11-30 14:41
    CST) — el asistente dice por voz \"Reproduciendo\" / \"En pausa\",
    cuando empieza una descarga y cuántas faltan, y cuando se activa, se
    cancela o termina el temporizador. Interruptor propio en Ajustes del
    reproductor → Asistente de voz (\"Anunciar por voz lo que pasa\",
    apagado por defecto; mismo motor y mismas voces que el anuncio de la
    canción). Las descargas solo anuncian el cambio de sesión (de 0 a N
    y de N a 0), no cada canción, para no encadenar anuncios en una
    descarga en lote. No se dice \"Reproduciendo\" justo después del
    título de la canción (el fundido entre canciones), y el fin del
    temporizador suprime el \"En pausa\" que vendría después.
13. #83 Volumen propio de la aplicación — YA EXISTÍA en la app (el
    deslizador de volumen del menú del reproductor, independiente del
    volumen del sistema: `playerVolume` → `player.volume`). En v1.9 se
    rotuló para el lector de pantalla (\"Volumen de la aplicación\").
14. #125 Resumen semanal — botón \"Escuchar resumen de la semana\" en
    Estadísticas, junto al resumen del día (#124): cuenta los últimos 7
    días (hoy incluido) con la misma consulta del resumen diario.
15. #130 Aniversarios de la aplicación — cuando M Music cumple un mes o
    un año sonando con Diego (desde la fecha de la primera instalación),
    lo felicita por voz al abrir la aplicación y deja una notificación
    (canal \"Aniversarios\"), solo una vez al día (se guarda la fecha
    celebrada). Si se instaló un día 31, en los meses cortos no hay
    aniversario ese mes.
16. #15 Pausa cuando llega algo — cuando llega una notificación o una
    nota de voz, la música se pausa (no solo baja el volumen) para que
    Diego pueda escuchar lo que llegó; no se reanuda sola. Interruptor
    en Ajustes del reproductor → Varios (apagado por defecto). Necesita
    permiso de acceso a notificaciones: al activar sin permiso se abre
    la pantalla del sistema para darlo y se avisa con un mensaje. Las
    notificaciones de la propia M Music no pausan.

No entraron en v1.9 (se dejan para después, con motivo):
- #127 Avisos de lanzamientos nuevos — APLAZADO a v1.10 (PRIMERO):
  necesita infraestructura de sondeo por artista (consultar los
  últimos lanzamientos de cada artista seguido con innertubex, guardar
  el conjunto de lanzamientos ya conocidos y avisar con una
  notificación diaria); demasiado grande para añadirlo limpio a v1.9.
- #145 Iconos de temporada — APLAZADO a v1.10: el icono actual es un
  PNG fijo; las variantes de temporada hay que dibujarlas y luego
  cambiar entre ellas con alias de actividad.
- #146 Modo prestado — APLAZADO: se solapa con el bloqueo de la app (#147,
  ya en v1.9); ocultar el contenido personal necesitaría tapar listas,
  historial y estadísticas en toda la interfaz, no es un cambio limpio
  en una versión.
- #74 Copia completa a Google Drive — APLAZADO: la aplicación no tiene
  ninguna integración con la API de Drive; el respaldo automático (#73)
  deja el zip en el teléfono y se puede subir a Drive a mano.
- #75 Copia protegida con huella o código — APLAZADO: no hay dónde guardar
  un PIN propio de la app de forma segura; el bloqueo de la app (#147)
  cubre la misma necesidad (nadie abre la app sin huella/PIN).
- #62 Bajar en varios tramos a la vez — no se intentó en v1.9 (la descarga
  en un solo tramo con reintento entero sigue valiendo).

## v1.9.1 — FIX "ME GUSTA" NO SE MARCA (bug de Diego, 30 nov 20:40 CST)

Bug: al dar "Me gusta" a una canción no se marcaba, con NINGUNA canción.
Causa verificada en código: `MusicService.toggleLike()` hacía
`currentSong.first()` y si era null no hacía NADA. `currentSong` es un
flow de la base de datos (`currentMediaMetadata.flatMapLatest {
database.song(it?.id) }`): si la canción NO está guardada en la
biblioteca, emite null. Además el `database.query { update(song) }` es un
Room @Update: si la fila no existe, no actualiza nada. Y el servicio
NUNCA insertaba la canción en la BD al empezar a sonar. Por eso "no se
marca" — sin error ni aviso.
Arreglo (MusicService.kt, mínimo): si `currentSong` es null, se construye
la SongEntity desde `currentMediaMetadata` (o `player.currentMetadata`) y
se inserta con me gusta mediante el helper `insert(metadata) { ... }`
(mismo patrón que ya usaba YouTubeSongMenu.kt:255); la UI lee `liked` del
flow de la BD, así que al insertar el flow re-emite y el corazón se marca.
El like se sigue sincronizando a YouTube (syncUtils.likeSong) y la canción
queda guardada en la biblioteca (inLibrary), como ya hacía
SongEntity.toggleLike. El mismo arreglo se aplicó a
`toggleEpisodeSaveForLater` (insert IGNORE + update, para episodios que
aún no están en la biblioteca).
UI verificada (las 3 entradas disparan toggleLike con doble-tap de lector,
sin el patrón roto de v1.5): Player.kt FilledIconButton onClick (~1245) y
ResizableIconButton onClick (~1989), MiniPlayer.kt:1131 Box .clickable,
SongMenu.kt:528 (canciones de biblioteca) y YouTubeSongMenu.kt:255 (ya
insertaba si no estaba en la BD). Ninguna necesitó cambio.
Diego confirmó (30 nov 20:44 CST) que le da Me gusta en LOS 3 lugares
(reproductor grande, mini reproductor y menú de la canción) y en ninguno
se marca — confirma que la causa está en el backend compartido, no en un
botón. Por eso el fix cubre los 3 caminos, y se encontraron 2 más del
mismo tipo en los menús:
- QueueMenu.kt (menú de la cola): el like insertaba la canción con
  `database.transaction {}` (ASÍNCRONO, fire-and-forget) y luego leía
  `database.song(id).firstOrNull()` — la lectura ganaba la carrera, dbSong
  era null y no se hacía nada. Fix: `database.withTransaction {}` (suspend,
  espera a que el insert termine antes de leer).
- SongMenu.kt: su like (y su rama de episodios) usaba solo `update()` —
  no-op si la canción no está en la BD. Fix: insert IGNORE + update, igual
  que en el servicio. YouTubeSongMenu.kt:255 ya lo hacía bien y no se tocó.

## v2.0 — PRIMERO (decisión de Diego 2026-11-30 14:35 CST)

1. "Mis archivos" — ALTERNATIVA ELEGIDA POR DIEGO a #45 (ver abajo):
   sección en M Music que lee los archivos de audio del teléfono
   (carpeta Música, vía MediaStore: MP3, M4A, FLAC, OGG, WMA), los lista
   y los reproduce dentro de M Music, con opción de añadirlos a listas,
   todo rotulado en español para lector de pantalla. NO hace falta subir
   nada a ningún lado: solo leer y reproducir del teléfono.
   Notas de diseño para v2.0: consultar MediaStore Audio
   (EXTERNAL_CONTENT_URI) con los tipos MIME de audio; reproducir
   archivos locales con ExoPlayer mediante su Uri (la cola actual usa
   MediaMetadata de YouTube Music — habrá que ver cómo encaja un archivo
   local en la cola y en el minirreproductor); añadir a lista requiere
   una entrada local en la base de datos. El flujo de subida de archivos
   a YouTube Music YA existe en la app (botón de subir en Biblioteca →
   Canciones), pero "Mis archivos" NO sube nada: es solo lectura local.
   Permiso necesario: lectura de audio del teléfono (READ_MEDIA_AUDIO
   en Android 13+, o el permiso de almacenamiento en versiones viejas).

## v1.10 — ALCANCE (decisión de Diego 2026-11-30 14:50 CST)

Diego: "las primeras cinco funciones y después las otras son y después
las otras cuatro funciones pero con los dos grupos en la misma versión".
Es decir: los 9 grupos de funciones restantes van TODOS en la MISMA
versión, la 1.10 — primero los cinco primeros grupos y después los
otros cuatro, pero en la misma versión. NO empezar v1.10 todavía:
primero terminar y entregar v1.9. "Mis archivos" sigue siendo lo
PRIMERO de v2.0 (decisión anterior de Diego), NO de v1.10.

Orden de los 9 grupos (con los números del inventario de 162):

1. Modo DJ — #9 (calcular el ritmo/BPM y mezclar en el compás).
2. Efectos de audio — #84 reverberación, #85 exciter, #86 audio 8D,
   #87 juegos del audio 8D, #88 movimiento de audio, #90 mezclar
   sonidos de ambiente, #91 ondas binaurales, #92 prueba de audición,
   #93 visualizador. (#89 karaoke NO entra: bloqueado, necesita
   separación de voces.)
3. Rutinas + Lugares + Cápsulas del tiempo — #101 rutinas, #102
   condiciones, #103 acciones, #104 plantillas, #106 accesos rápidos
   de rutinas; #107 guardar lugares frecuentes, #108 al llegar a un
   lugar suena su lista; #109 cápsulas del tiempo. (#105 alarmas YA
   existe.)
4. Leer notificaciones en voz alta + Control remoto — #118 leer
   notificaciones, #119 solo en el auto, #120 leer también el mensaje
   o solo quién escribe, #121 no lee todo; #122 controlar desde otro
   teléfono/tableta/televisor, #123 (navegador con PIN).
5. Modo prestado + Copia completa a Google Drive — #146 modo prestado
   y #74 copia completa a Google Drive.
6. Radio por estado de ánimo — #23.
7. Asistente (órdenes y presencia) — #99 órdenes por voz para la
   música, #100 el asistente sin abrir la aplicación, #96 una voz
   distinta para cada dispositivo, #16 bajar la música cuando habla el
   asistente.
8. Salud y bienestar — #148 protección de la audición, #149 resumen de
   escucha con auriculares, #150 respiración guiada, #151 sonido de
   ambiente automático, #152 modo estudio, #153 brújula, #154 alertas
   del entorno, #155 reloj de mesa, #156 dedicatorias.
9. Lo que quede de asistente/rankings/radio (si no entró en v1.9) —
   elegir una voz en específico dentro del motor, rankings
   año/mes/semana/día/radio, radio con locutor que no repite. OJO:
   estos tres NO están en el inventario de 162 funciones (no se
   encontraron en FUNCIONES-COMPLETAS.md con esos nombres); son
   funciones que Diego nombró el 2026-11-30 14:50 CST. Ninguna entró
   en v1.9, así que van aquí.

Fuera de los 9 grupos (quedan para después de v1.10): #62 bajar en
varios tramos a la vez y #89 karaoke (bloqueado, ver arriba).

## v1.10 — INICIO DE SESIÓN CON GOOGLE DESDE EL INICIO (Diego, 30 nov 17:41 CST)

Problema: una persona a la que Diego compartió v1.9 no encontraba cómo
iniciar sesión con Google; en la ventana Cuenta encontró "Iniciar sesión
con token" (inicio avanzado) y no la de Google. Diego: que en la siguiente
versión se pueda iniciar sesión con Google DE INICIO y que la PRIMERA
opción que aparezca sea esa, para no enredarla.

Alcance: al abrir la app por primera vez SIN sesión, mostrar una pantalla
de bienvenida ANTES de la principal, con dos opciones claras, en este
orden: (1) "Iniciar sesión con Google" (primera y principal — abre el
LoginScreen actual, WebView a accounts.google.com); (2) "Seguir sin
cuenta" (la cuenta SIGUE siendo opcional — decisión de Diego: sin cuenta
se escucha, se reproduce y se descarga; solo CON cuenta se sincroniza la
biblioteca). La pantalla solo aparece si no hay sesión; una vez iniciada
la sesión no vuelve a salir. La opción "Iniciar sesión" de la ventana
Cuenta se queda como está (ya es la primera ahí); el "Iniciar sesión con
token" se queda, pero NO es la primera opción en ningún lado.

## Pendientes para v1.10 y siguientes (por prioridad)

### Biblioteca y listas
- #45 Subir tus propias canciones — SUSTITUIDA POR DECISIÓN DE DIEGO
  (2026-11-30 14:35 CST): en vez de subir las canciones a YouTube Music
  (innertubex no tiene API de subida, bloqueado), se hace "Mis archivos"
  (v2.0, primero). #45 queda CERRADA como "no se hace": no reintentarlo.

### Descargas
- #62 Bajar en varios tramos a la vez — no implementado en v1.8 (descarga
  en un solo tramo; si un tramo falla se reintenta la descarga entera).
- #65 Descargar audio desde el lector de pantalla — cubierto en la práctica
  en v1.8: la descarga es un elemento del menú con su nombre, legible por
  el lector; no hay una acción aparte.

### Reproductor y sonido
- #9 Modo DJ — calcular el ritmo (BPM) y mezclar en el compás. Difícil:
  necesita análisis de audio en el dispositivo.
- #15 Pausa cuando llega algo — EN v1.9.
- #83 Volumen propio de la aplicación — EN v1.9 (ya existía; se rotuló
  el deslizador para el lector de pantalla).
- #84 Reverberación, #85 Exciter, #86 Audio 8D, #88 Movimiento de audio,
  #93 Visualizador — efectos de audio nuevos (procesadores de audio).
- #87 Juegos del audio 8D, #91 Ondas binaurales, #92 Prueba de audición,
  #90 Mezclar sonidos de ambiente.
- #89 Modo karaoke (quitar la voz) — NO se puede reimplementar limpio en
  el teléfono: necesita separación de voces (modelo de IA pesado) que
  Mili Music hace con su propio servicio. Queda fuera salvo otra vía.
- #79 Cambiar de perfil de ecualizador según el dispositivo,
  #80 Asignar un perfil a un Bluetooth por su nombre.
- #16 Bajar la música cuando habla el asistente — depende del asistente
  (#94–#99); se revisa cuando el asistente esté completo.

### Asistente de voz (#94–#100)
- #96 Una voz distinta para cada dispositivo.
- #98 Anunciar por voz lo que pasa — EN v1.9.
- #99 Órdenes por voz para la música (poner canción, repetir, cola, letra…).
- #100 El asistente sin abrir la aplicación (complemento aparte).

### Rutinas, alarmas, lugares, cápsulas
- #101–#104 Rutinas (condiciones, acciones, plantillas), #106 Accesos
  rápidos de rutinas. #105 Alarmas YA existe.
- #107–#108 Lugares (al llegar suena su lista) — necesita ubicación.
- #109 Cápsulas del tiempo.

### Notificaciones, control remoto, resúmenes
- #118–#121 Leer notificaciones en voz alta — necesita permiso de acceso
  a notificaciones.
- #122–#123 Control remoto (otro teléfono, navegador con PIN).
- #125 Resumen semanal — EN v1.9. #130 Aniversarios de la aplicación —
  EN v1.9. #127 Avisos de lanzamientos nuevos — PRIMERO en v1.10 (ver
  arriba, en v1.9).

### Respaldo
- #74 Copia completa a Google Drive (en la propia cuenta de Google) —
  APLAZADO en v1.9: sin integración con la API de Drive; el respaldo
  automático (#73, ya en v1.9) deja el zip y se sube a mano.
- #75 Copia protegida con huella o código — APLAZADO en v1.9: no hay
  dónde guardar un PIN propio de forma segura; el bloqueo de la app
  (#147, ya en v1.9) cubre la misma necesidad.
  (#73 Respaldo automático y #76 Restaurar YA existen.)

### Accesibilidad y apariencia
- #143 Modo de baja visión, #144 Daltonismo, #147 Bloquear la aplicación —
  EN v1.9.
- #145 Iconos de temporada — PRIMERO en v1.10 (ver arriba, en v1.9).
- #162 Descanso y letra — en parte existe (tamaño de letra de la letra);
  faltan pausas de descanso y lectura línea por línea.
- #146 Modo prestado — APLAZADO en v1.9 (se solapa con #147; tapar todo
  el contenido personal no es un cambio limpio en una versión).

### Salud y bienestar
- #148 Protección de la audición, #149 Resumen de escucha con auriculares,
  #150 Respiración guiada, #151 Sonido de ambiente automático,
  #152 Modo estudio, #153 Brújula, #154 Alertas del entorno,
  #155 Reloj de mesa, #156 Dedicatorias.

### Otros
- #23 Radio por estado de ánimo.
- #158 Compartir con mensaje — EN v1.8.
- #159 Apoyar al desarrollador — NO APLICA a M Music: Diego es ahora el
  desarrollador; no hay donación en su propia aplicación.
- #160 Modo ligero (apagar funciones pesadas en teléfonos con poca memoria).
- #127 Avisos de lanzamientos nuevos — PRIMERO en v1.10 (ver arriba).

### Actualizador dentro de la aplicación (decisión de Diego, 30 nov 15:57 CST)
- M Music YA tenía actualizador (Updater.kt, UPDATER_AVAILABLE=true, apunta a diegotoribio602-a11y/M-Music desde v1.1), pero nunca encontraba nada porque Nina NO publicaba releases en GitHub.
- CAMBIO DE REGLA (30 nov 2026): a partir de v1.9, CADA versión de M Music lleva su GitHub release (tag vX.Y, asset "M-Music-X.Y.apk") para que el actualizador funcione. La regla anterior de "NO GitHub release" queda REVERSADA por petición de Diego.
- v1.9 publicado en GitHub el 30 nov 15:58 CST (tag v1.9, asset "M-Music-1.9.apk", 27,522,365 bytes, verificado con gh api releases/latest).
- Ruta para Diego: M Music → Ajustes → "Actualizador" → "Buscar actualizaciones". También aparece "Nueva versión disponible" en Cuenta cuando hay una.
- No hace falta ningún cambio de código: la comparación de versiones es correcta (BASE_VERSION_NAME es la versión limpia, p. ej. "1.9", y el tag "v1.9" da "1.9").
