package com.mhdadev.vocabwidget

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object WordStore {
    private const val PREFS_NAME = "vocab_prefs"
    private const val KEY_WORD = "word"
    private const val KEY_PART_OF_SPEECH = "part_of_speech"
    private const val KEY_DEFINITION = "definition"
    private const val KEY_DATE = "date"
    private const val KEY_HISTORY = "word_history"

    data class TodayWord(
        val word: String,
        val partOfSpeech: String,
        val definition: String
    )

    fun getRecentWords(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_HISTORY, "") ?: ""
    }

    fun save(context: Context, word: String, partOfSpeech: String, definition: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val history = prefs.getString(KEY_HISTORY, "") ?: ""
        val updatedHistory = if (history.isBlank()) word else "$history, $word"

        prefs.edit()
            .putString(KEY_WORD, word)
            .putString(KEY_PART_OF_SPEECH, partOfSpeech)
            .putString(KEY_DEFINITION, definition)
            .putString(KEY_DATE, todayString())
            .putString(KEY_HISTORY, updatedHistory)
            .apply()
    }

    fun read(context: Context): TodayWord? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val word = prefs.getString(KEY_WORD, null) ?: return null
        val date = prefs.getString(KEY_DATE, null) ?: return null
        if (date != todayString()) return null
        return TodayWord(
            word = word,
            partOfSpeech = prefs.getString(KEY_PART_OF_SPEECH, "") ?: "",
            definition = prefs.getString(KEY_DEFINITION, "") ?: ""
        )
    }

    private fun todayString(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
}