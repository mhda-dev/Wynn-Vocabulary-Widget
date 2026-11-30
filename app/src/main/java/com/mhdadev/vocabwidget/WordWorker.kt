package com.mhdadev.vocabwidget

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.updateAll
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.ai.client.generativeai.GenerativeModel

class WordWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        // 1. Check if we already have today's word
        val existing = WordStore.read(applicationContext)
        if (existing != null) {
            Log.d("WORD_WORKER", "Today's word already exists: ${existing.word}. Skipping.")
            return Result.success()
        }

        // 2. Fetch from Gemini
        return try {
            val recentWords = WordStore.getRecentWords(applicationContext)
            Log.d("WORD_WORKER", "Recent words: $recentWords")

            val prompt = """
                You are a vocabulary coach. Generate exactly ONE sophisticated English vocabulary word.

                Requirements:
                - The word must be at least B2 level (upper-intermediate or above).
                - Avoid extremely common words like "happy", "big", "good", "run", "nice".
                - Pick from diverse domains: philosophy, science, literature, psychology, art, nature.
                - Do NOT repeat any word from this list of recently used words: $recentWords

                Reply in EXACTLY this format, nothing else:
                WORD - (part of speech) definition

                Example:
                Ephemeral - (adjective) Lasting for a very short time.
            """.trimIndent()

            val model = GenerativeModel(
                modelName = "gemini-3.5-flash-lite",
                apiKey = BuildConfig.GEMINI_API_KEY
            )
            val response = model.generateContent(prompt)
            val text = response.text

            if (text == null) {
                Log.e("WORD_WORKER", "Empty response from Gemini")
                return Result.retry()
            }

            Log.d("WORD_WORKER", "Gemini said: $text")

            // 3. Parse "WORD - (part of speech) definition"
            val regex = Regex("^(.+?)\\s*-\\s*\\(([^)]+)\\)\\s*(.+)$")
            val match = regex.matchEntire(text.trim())

            if (match == null) {
                Log.e("WORD_WORKER", "Could not parse: $text")
                return Result.retry()
            }

            val word = match.groupValues[1].trim()
            val pos = match.groupValues[2].trim()
            val def = match.groupValues[3].trim()

            // 4. Save to disk
            WordStore.save(applicationContext, word, pos, def)
            Log.d("WORD_WORKER", "Saved: word=$word / pos=$pos / def=$def")

            // 5. Refresh the widget so it shows the new word
            SimpleWidget().updateAll(applicationContext)
            Log.d("WORD_WORKER", "Widget refreshed")

            Result.success()
        } catch (e: Exception) {
            Log.e("WORD_WORKER", "Error: ${e.message}", e)
            Result.retry()
        }
    }
}