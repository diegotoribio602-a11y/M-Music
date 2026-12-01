# BUILD-LOG — M Music v1.10 (los 9 grupos + cambios de Diego del 1 dic)

- Fecha: 2026-12-01 (CST)
- Versión: versionCode 12, versionName 1.10+<commit> (el sufijo lo pone el
  build con METROLIST_BUILD_COMMIT = github.sha).
- Base: Metrolist v13.7.0, package com.diego.mmc.
- Construcción: push a GitHub (diegotoribio602-a11y/M-Music), GitHub Actions
  compila :app:assembleFossRelease con la llave de Diego (secrets ya
  configurados). Local NO compila (sin distribución de Gradle en el
  sandbox; el wrapper no puede descargarla).

## Alcance (Diego, 30 nov + 1 dic)

1. **#127 Avisos de lanzamientos nuevos** (PRIMERO): worker diario que
   revisa los artistas marcados y avisa cuando hay lanzamiento nuevo.
   La primera revisión solo guarda lo que ya hay, sin avisar.
2. **#145 Iconos de temporada**: el icono cambia solo según la fecha
   (Navidad, Año Nuevo, San Valentín, Día de la Madre, Día del Padre,
   Fiestas Patrias, Día de Muertos, cumpleaños de instalación).
3. **Pantalla de bienvenida**: al abrir por primera vez sin sesión,
   "Iniciar sesión con Google" primero y "Seguir sin cuenta" debajo.
   La cuenta sigue siendo opcional.
4. **SIN inicio con token** (función #67 eliminada por completo): solo
   "Iniciar sesión con Google" (#66), en la opción Cuenta.
5. **Actualización automática**: la aplicación se actualiza sola, sin
   buscar en Ajustes > Actualizador.
6. **Novedades al abrir**: después de actualizar, al abrir por primera
   vez muestra las novedades de esa versión (solo las de esa versión).
7. **Grupo 1 — #9 Modo DJ**: aprende el ritmo (BPM) de cada canción al
   sonar (análisis de inicio de notas + autocorrelación, 60–180 BPM),
   lo guarda, iguala la velocidad entre canciones (0,8–1,25) y mezcla
   con fundido.
8. **Grupo 2 — efectos #84–#93**: reverberación (5 ambientes), exciter,
   audio 8D (con juego de dirección), sonidos de ambiente generados en
   el teléfono (lluvia, viento, olas, bosque, fuego, noche), ondas
   binaurales (relajación, concentración, sueño, energía), prueba de
   audición (6 frecuencias × 2 oídos, perfil de ganancia + balance),
   visualizador de 32 bandas y perfil de ecualizador por dispositivo
   (se aplica solo al conectar ese dispositivo).
9. **Grupo 3 — rutinas/lugares/cápsulas #101–#109**: rutinas por hora y
   día (poner lista, decir algo, volumen, silencio, abrir aplicación),
   lugares con GPS (al llegar, pone una lista), cápsulas del tiempo
   (mensaje + canción que se abre en 1/3/6/12/60 meses).
10. **Grupo 4 — notificaciones + control remoto #118–#123**: lee las
    notificaciones en voz alta (opcional solo en el coche), y control
    remoto por Wi-Fi (página web local con PIN: ver, reproducir,
    pausar, siguiente, anterior, volumen).
11. **Grupo 5 — #146 modo prestado + #74 copia a Drive**: modo prestado
    (solo la canción y reproducir/pausar/anterior/siguiente; salir pide
    huella o PIN del teléfono) y copia de seguridad completa a una
    carpeta de Google Drive elegida por el usuario.
12. **Grupo 6 — #23 radio por estado de ánimo**: 8 ánimos; toma una
    canción semilla de la biblioteca (con el ritmo que encaja, si hay
    ritmos medidos) o busca en YouTube, y arranca la radio.
13. **Grupo 7 — órdenes por voz #99/#100/#96/#16**: órdenes en español
    (poner canción, parecidas, repetir, qué canción sigue, canción
    número X, temporizador, más rápido/lento, más agudo/grave,
    descarga, letra, crear/renombrar lista, pausa, siguiente, anterior,
    volumen); mosaico de ajustes rápidos que abre el asistente y
    escucha; una voz distinta por dispositivo; bajar la música mientras
    habla el asistente.
14. **Grupo 8 — salud #148–#156**: protección auditiva (avisa por
    volumen alto, por muchos minutos con audífonos y por límite diario;
    modo avisar y bajar), resumen de minutos con audífonos, respiración
    guiada (voz + vibración + la música respira), modo estudio
    (25-5, 50-10 o minutos propios), sonido ambiente automático según
    la hora, brújula (dice la dirección en voz alta), alertas del
    entorno (el micrófono avisa de sonidos muy fuertes; nada se guarda
    ni se envía), reloj de mesa y dedicatorias (graba una nota de voz
    y la manda por WhatsApp).
15. **Grupo 9 — voz del asistente, rankings y radio con locutor**:
    voz concreta del motor para el asistente, rankings (día/semana/mes/
    año, con el periodo guardado) y radio con locutor que no repite
    (anuncia cada canción y salta las que ya sonaron en esa radio).

## Decisiones de diseño

- Sin subida de versión de la base de datos Room (no se pudo validar la
  migración 39→40 sin el esquema 39; solo hay hasta 38). Todos los datos
  nuevos de v1.10 van como JSON en DataStore.
- La radio con locutor que no repite salta la canción si ya sonó en la
  misma radio (máximo 10 saltos seguidos, para no quedarse dando
  vueltas en una cola corta).

## Verificación

- Revisión de código de cada grupo (ver lista por función en el reporte
  al agente principal). Compilación: GitHub Actions (run por confirmar).
- El APK se verifica con aapt2 (versión 1.10, vCode 12), apksigner
  (misma llave que v1.9.1) y SHA-256 antes de entregarlo.

## Entrega (2026-12-01)

- Intentos de compilación: run 46726259765 FALLÓ dos veces — primero la
  descarga del plugin Hilt 2.60.1 (caída transitoria de la caché de
  GitHub), luego recursos duplicados `place_radius` y `capsule_add`
  (commit 334f1be); run 46727155248 FALLÓ con 124 errores de Kotlin
  (TopAppBar/IconButton equivocados, LocalPlayerConnection anulable,
  imports que faltaban, withContext fuera de corrutina, etc. — commit
  2e47685). Run 46728741339 VERDE en 8m10s (commit 2e47685).
- APK: `M-Music-1.10.apk`, 27,760,301 bytes, SHA-256
  e46c34868d8743de6a9abe6140adabc744f23564b2e3864e64643c2d5a111e49,
  MD5 f0d5664bc13f99a91d2dc33c52e9ec22, package com.diego.mmc,
  versionCode 12, versionName 1.10+2e47685.
- apksigner: VERIFIED (esquema v2), 1 firmante, certificado SHA-256
  611012d029c37e3f803c1bf1dba6e8c7c9476241f4c9b6bd97d0308b571cf931
  — la MISMA llave que v1.9.1 (actualiza encima sin problemas).
- GitHub release: https://github.com/diegotoribio602-a11y/M-Music/releases/tag/v1.10
- Drive: archivo `1i3-xsMF9tWAyLBzeJBEFpoMjEy-fbccq` ("M-Music-1.10.apk",
  raíz de Mi unidad), tamaño y MD5 verificados iguales al local.
  Enlace: https://drive.google.com/file/d/1i3-xsMF9tWAyLBzeJBEFpoMjEy-fbccq/view?usp=drivesdk
- COMPARTIR PENDIENTE: el cambio a "cualquier persona con el enlace"
  fue denegado por política en el trabajo en segundo plano
  (approval_id connector-attempt-b00450764d9004a2603b8994456edee30598345213786a7168ab74f996198402):
  necesita la aprobación de Diego desde el chat principal. El archivo
  ya está en SU Drive, así que él lo puede abrir; el enlace público
  queda pendiente de que él apruebe el compartir.
- NO entregado a Diego todavía: el agente principal decide cuándo y
  cómo enviarle el enlace (solo en su propio mensaje).
