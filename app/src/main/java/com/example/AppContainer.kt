package com.example

import android.content.Context
import com.example.ai.AriyanCoachEngine
import com.example.data.local.EnglishShikhiDatabase
import com.example.data.local.PreferencesRepository
import com.example.data.repository.LearningRepository
import com.example.speech.SpeechHelper

class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val database: EnglishShikhiDatabase by lazy {
        EnglishShikhiDatabase.getInstance(appContext)
    }

    val preferencesRepository: PreferencesRepository by lazy {
        PreferencesRepository(appContext)
    }

    val learningRepository: LearningRepository by lazy {
        LearningRepository(
            statsDao = database.learnerStatsDao(),
            progressDao = database.lessonProgressDao(),
            savedWordDao = database.savedWordDao(),
            noteDao = database.noteDao(),
            historyDao = database.historyDao(),
            dailyActivityDao = database.dailyActivityDao(),
            chatMessageDao = database.chatMessageDao(),
            skillStatDao = database.skillStatDao(),
            shopInventoryDao = database.shopInventoryDao(),
            purchaseHistoryDao = database.purchaseHistoryDao(),
            questClaimDao = database.questClaimDao()
        )
    }

    val speechHelper: SpeechHelper by lazy {
        SpeechHelper(appContext)
    }

    val coachEngine: AriyanCoachEngine by lazy {
        AriyanCoachEngine()
    }
}
