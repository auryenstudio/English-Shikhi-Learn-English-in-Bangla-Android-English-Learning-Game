package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.ui.AiTutorViewModel
import com.example.ui.EnglishShikhiApp
import com.example.ui.MainViewModel

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        appContainer = AppContainer(applicationContext)
        val mainViewModel = ViewModelProvider(
            this,
            MainViewModel.Factory(
                repository = appContainer.learningRepository,
                preferencesRepository = appContainer.preferencesRepository
            )
        )[MainViewModel::class.java]

        val aiTutorViewModel = ViewModelProvider(
            this,
            AiTutorViewModel.Factory(
                coachEngine = appContainer.coachEngine,
                repository = appContainer.learningRepository
            )
        )[AiTutorViewModel::class.java]

        setContent {
            EnglishShikhiApp(
                mainViewModel = mainViewModel,
                aiTutorViewModel = aiTutorViewModel,
                speechHelper = appContainer.speechHelper
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::appContainer.isInitialized && isFinishing) {
            appContainer.speechHelper.release()
        }
    }
}
