package com.example.catsdogsnature

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper

object AnimalSoundHelper {

    private const val VOLUME = 80
    private const val CAT_TONE_DURATION_MS = 180
    private const val DOG_FIRST_TONE_MS = 80
    private const val DOG_PAUSE_MS = 60
    private const val DOG_SECOND_TONE_MS = 120

    fun playCatSound(context: Context) {
        val resId = context.resources.getIdentifier("meow", "raw", context.packageName)
        if (resId != 0) {
            playWithMediaPlayer(context, resId)
        } else {
            playCatToneFallback()
        }
    }

    fun playDogSound(context: Context) {
        val resId = context.resources.getIdentifier("bark", "raw", context.packageName)
        if (resId != 0) {
            playWithMediaPlayer(context, resId)
        } else {
            playDogToneFallback()
        }
    }

    fun playFishSound(context: Context) {
        val resId = context.resources.getIdentifier("fish", "raw", context.packageName)
        if (resId != 0) {
            playWithMediaPlayer(context, resId)
        } else {
            playFishToneFallback()
        }
    }

    /**
     * MediaPlayer корректно декодирует MP3 (в отличие от SoundPool, который даёт скрежет).
     */
    private fun playWithMediaPlayer(context: Context, resId: Int) {
        val appContext = context.applicationContext
        try {
            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    android.media.AudioAttributes.Builder()
                        .setUsage(android.media.AudioAttributes.USAGE_GAME)
                        .setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                setDataSource(appContext, android.net.Uri.parse("android.resource://${appContext.packageName}/$resId"))
                setOnPreparedListener { it.start() }
                setOnCompletionListener { it.release() }
                setOnErrorListener { _, _, _ -> true }
                prepareAsync()
            }
        } catch (_: Exception) {
            // не удалось воспроизвести файл — молча игнорируем
        }
    }

    private fun playCatToneFallback() {
        playToneSafe {
            it.startTone(ToneGenerator.TONE_PROP_BEEP, CAT_TONE_DURATION_MS)
        }
    }

    private fun playDogToneFallback() {
        playToneSafe { toneGen ->
            toneGen.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, DOG_FIRST_TONE_MS)
            Handler(Looper.getMainLooper()).postDelayed({
                toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, DOG_SECOND_TONE_MS)
            }, (DOG_FIRST_TONE_MS + DOG_PAUSE_MS).toLong())
        }
    }

    private fun playFishToneFallback() {
        playToneSafe {
            it.startTone(ToneGenerator.TONE_PROP_ACK, 100)
        }
    }

    private fun playToneSafe(block: (ToneGenerator) -> Unit) {
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, VOLUME)
            block(toneGen)
            Handler(Looper.getMainLooper()).postDelayed({
                toneGen.release()
            }, 500)
        } catch (e: Exception) {
            // Игнорируем ошибки воспроизведения
        }
    }
}
