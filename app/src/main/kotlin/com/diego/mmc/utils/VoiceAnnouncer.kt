/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.diego.mmc.utils

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.diego.mmc.constants.AssistantTtsEngineKey
import com.diego.mmc.constants.AssistantTtsPitchKey
import com.diego.mmc.constants.AssistantTtsRateKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import timber.log.Timber
import java.util.Locale
import kotlin.coroutines.resume

/**
 * M Music v1.8 (#94, #95, #97, #124): voz del asistente.
 *
 * Usa el motor TTS del sistema (o el elegido en Ajustes) para anunciar
 * la canción que suena y leer el resumen del día. No es un servicio en la
 * nube: todo pasa en el teléfono, con el motor que el usuario ya tiene.
 */
class VoiceAnnouncer(
    private val context: Context,
) {
    private var tts: TextToSpeech? = null
    private var readyEngine: String? = null
    private var initializing = false

    /**
     * Motores TTS instalados en el teléfono (para el selector de Ajustes).
     * Se pregunta al PackageManager (sin crear un motor TTS) y se devuelve
     * la misma información que TextToSpeech.getEngines(): el nombre es el
     * paquete del motor y la etiqueta es el nombre que ve el usuario.
     * Necesita el intent TTS_SERVICE en <queries> del manifiesto (API 30+).
     */
    fun availableEngines(): List<TextToSpeech.EngineInfo> =
        try {
            val intent = Intent(TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE)
            val pm = context.packageManager
            val services =
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    pm.queryIntentServices(intent, PackageManager.ResolveInfoFlags.of(0))
                } else {
                    @Suppress("DEPRECATION")
                    pm.queryIntentServices(intent, 0)
                }
            services.mapNotNull { resolve ->
                val serviceInfo = resolve.serviceInfo ?: return@mapNotNull null
                val label = resolve.loadLabel(pm)?.toString().orEmpty()
                TextToSpeech.EngineInfo().apply {
                    name = serviceInfo.packageName
                    this.label = label
                    icon = 0
                }
            }
        } catch (e: Exception) {
            Timber.tag(TAG).w(e, "Could not list TTS engines")
            emptyList()
        }

    private suspend fun enginePreference(): String {
        val prefs = context.dataStore.data.first()
        return prefs[AssistantTtsEngineKey].orEmpty()
    }

    private suspend fun ratePreference(): Float {
        val prefs = context.dataStore.data.first()
        return prefs[AssistantTtsRateKey] ?: 1f
    }

    private suspend fun pitchPreference(): Float {
        val prefs = context.dataStore.data.first()
        return prefs[AssistantTtsPitchKey] ?: 1f
    }

    /**
     * Inicializa el motor (una sola vez; si el motor elegido cambió,
     * se reinicializa). Devuelve true si quedó listo para hablar.
     */
    private suspend fun ensureInitialized(): Boolean {
        val engine = enginePreference().ifBlank { null }
        val current = tts
        if (current != null && readyEngine == engine) return true
        if (initializing) return false
        initializing = true
        try {
            current?.shutdown()
            tts = null
            readyEngine = null
            val result =
                withTimeoutOrNull(5000) {
                    suspendCancellableCoroutine { cont ->
                        try {
                            val engineName = engine
                            val instance =
                                TextToSpeech(context.applicationContext, { status ->
                                    if (status == TextToSpeech.SUCCESS) {
                                        cont.resume(true)
                                    } else {
                                        cont.resume(false)
                                    }
                                }, engineName)
                            tts = instance
                        } catch (e: Exception) {
                            Timber.tag(TAG).w(e, "Could not create TextToSpeech")
                            if (cont.isActive) cont.resume(false)
                        }
                    }
                } ?: false
            if (!result) {
                tts?.shutdown()
                tts = null
                return false
            }
            val instance = tts ?: return false
            val localeResult =
                instance.setLanguage(Locale("es", "MX")).takeIf { it >= TextToSpeech.LANG_AVAILABLE }
                    ?: instance.setLanguage(Locale("es")).takeIf { it >= TextToSpeech.LANG_AVAILABLE }
                    ?: instance.setLanguage(Locale.getDefault())
            if (localeResult < TextToSpeech.LANG_AVAILABLE) {
                Timber.tag(TAG).w("Spanish not available in the TTS engine")
            }
            instance.setSpeechRate(ratePreference().coerceIn(0.25f, 4f))
            instance.setPitch(pitchPreference().coerceIn(0.5f, 2f))
            instance.setOnUtteranceProgressListener(
                object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit
                    override fun onDone(utteranceId: String?) = Unit
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) = Unit
                    override fun onError(
                        utteranceId: String?,
                        errorCode: Int,
                    ) = Unit
                },
            )
            readyEngine = engine
            return true
        } finally {
            initializing = false
        }
    }

    /**
     * Dice el texto en voz alta. Devuelve false si el motor no está
     * disponible (entonces no se oye nada, pero la aplicación sigue).
     */
    suspend fun speak(text: String): Boolean {
        if (text.isBlank()) return false
        if (!ensureInitialized()) return false
        val instance = tts ?: return false
        return try {
            instance.speak(text, TextToSpeech.QUEUE_FLUSH, null, UTTERANCE_ID) == TextToSpeech.SUCCESS
        } catch (e: Exception) {
            Timber.tag(TAG).w(e, "Could not speak")
            false
        }
    }

    fun shutdown() {
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
        readyEngine = null
    }

    companion object {
        private const val TAG = "VoiceAnnouncer"
        private const val UTTERANCE_ID = "m_music_assistant"
    }
}
