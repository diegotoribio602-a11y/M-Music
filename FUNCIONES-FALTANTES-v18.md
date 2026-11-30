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

No entraron en v1.9 (se dejan para después, con motivo):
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

## Pendientes para v1.10 y siguientes (por prioridad)

### Biblioteca y listas
- #45 Subir tus propias canciones — NO se puede con la API actual de
  YouTube Music que usa la aplicación (innertubex no tiene subida);
  queda bloqueado salvo que aparezca otra vía.

### Descargas
- #62 Bajar en varios tramos a la vez — no implementado en v1.8 (descarga
  en un solo tramo; si un tramo falla se reintenta la descarga entera).
- #65 Descargar audio desde el lector de pantalla — cubierto en la práctica
  en v1.8: la descarga es un elemento del menú con su nombre, legible por
  el lector; no hay una acción aparte.

### Reproductor y sonido
- #9 Modo DJ — calcular el ritmo (BPM) y mezclar en el compás. Difícil:
  necesita análisis de audio en el dispositivo.
- #15 Pausa cuando llega algo — pausar (no solo bajar el volumen) cuando
  llega una notificación o nota de voz. Necesita permiso de acceso a
  notificaciones.
- #83 Volumen propio de la aplicación.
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
- #98 Anunciar por voz lo que pasa (reproduciendo, en pausa, descargas,
  temporizador).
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
- #125 Resumen semanal, #127 Avisos de lanzamientos nuevos,
  #130 Aniversarios de la aplicación.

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
- #145 Iconos de temporada.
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
- #127 Avisos de lanzamientos nuevos (ver arriba).
