# Settings order check — M Music v1.0 (Diego's requirement, 20:24 CST 2026-11-29)

Requirement: all options/settings in M Music must be arranged EXACTLY as in Mili Music
(same order, same placement), so Diego does not have to look for them in a different place.
Build is rename-only: nothing rearranged, renamed (UI), or moved.

## Verified (static check, 2026-11-29 ~20:26 CST)

- All 24 settings files present in the new tree (com/diego/mmc), 1:1 counterparts of the
  upstream Metrolist v13.7.0 files (com/metrolist/music). Cast files present for all
  flavors (foss/gms/izzy).
- Content comparison vs git HEAD (upstream v13.7.0), ignoring package/import lines:
  22 of 24 settings files byte-identical. The 2 that differ (ContentSettings.kt,
  SettingsScreen.kt) differ ONLY in fully-qualified package references inside the code
  (com.metrolist.music.* -> com.diego.mmc.*) — the same rename, no order/placement change.
- Main settings screen order (top to bottom, SettingsScreen.kt):
  1. Interfaz de usuario: Apariencia
  2. Reproductor y contenido: Reproductor y audio -> Contenido -> Traduccion de letras con IA
  3. Android Auto (solo si Android Auto esta instalado)
  4. Privacidad y seguridad: Privacidad
  5. Almacenamiento y datos: Almacenamiento -> Copia de seguridad y restauracion
  6. Sistema y acerca de: Enlaces predeterminados (Android 12+) -> Actualizador
     (si UPDATER_AVAILABLE) -> Registro de cambios -> Acerca de
     (+ Nueva version disponible, solo si hay una)
- Conclusion: the fork's settings order is the untouched Metrolist v13.7.0 order.

## Cannot verify from the inventory alone — for Diego's phone check

- FUNCIONES-COMPLETAS.md lists Mili Music's functions by area (28 areas), NOT in
  on-screen settings order, so it cannot confirm Mili Music's exact on-screen order.
  Diego must check on the phone that the settings appear in the same order as in
  Mili Music.

## IMPORTANT scope gap (for the parent to tell Diego plainly)

- Of Mili Music's 162 functions, 70 are [M] (from Metrolist) and 84 are [E]
  (Estiben's own additions: voice assistant #94-100, routines/alarms #101-106,
  places, time capsules, read notifications, remote control, spoken summaries,
  8D audio, karaoke, DJ mode, mood radio, smart playlists, download-as-file,
  Drive backup, borrowed mode, hearing protection, desk clock, dedications,
  light mode, etc.), plus 8 unconfirmed.
- This v1.0 rename-only build contains the [M] functions only. The [E] settings
  screens (voice assistant, routines, etc.) do NOT exist in the fork — there is
  no voice-assistant or routines settings file. Those 84 functions need to be
  reimplemented from scratch in the fork (their code is not public), in a later
  version. They cannot come from a rename.
- This does not change the settings ORDER of what is present, but Diego must know
  v1.0 does not yet have all 162 functions.
