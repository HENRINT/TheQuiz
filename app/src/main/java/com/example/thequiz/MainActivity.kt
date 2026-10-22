package com.example.thequiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.thequiz.ui.screens.EditQuizScreen
import com.example.thequiz.ui.screens.HomeScreen
import com.example.thequiz.ui.screens.QuizScreen
import com.example.thequiz.ui.theme.TheQuizTheme
import com.example.thequiz.ui.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {

    private val quizViewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TheQuizTheme {
                var currentScreen by remember { mutableStateOf("home") }
                val uiState by quizViewModel.uiState.collectAsState()

                when (currentScreen) {
                    "home" -> {
                        HomeScreen(
                            onStartQuiz1Click = {
                                quizViewModel.loadQuiz(1)
                                currentScreen = "quiz"
                            },
                            onStartQuiz2Click = {
                                quizViewModel.loadQuiz(2)
                                currentScreen = "quiz"
                            },
                            onEditQuiz1Click = {
                                currentScreen = "edit1"
                            },
                            onEditQuiz2Click = {
                                currentScreen = "edit2"
                            }
                        )
                    }
                    "quiz" -> {
                        QuizScreen(
                            state = uiState,
                            onOptionSelected = { index ->
                                quizViewModel.onOptionSelected(index)
                            },
                            onSubmitAnswer = {
                                quizViewModel.submitAnswer()
                            },
                            onNextQuestion = {},
                            onRestartClick = {
                                quizViewModel.resetQuiz()
                                currentScreen = "home"
                            }
                        )
                    }
                    "edit1" -> {
                        EditQuizScreen(
                            quizId = 1,
                            onSaveAndBackClick = { updatedQuestions ->
                                quizViewModel.setCustomQuiz(1, updatedQuestions)
                                currentScreen = "home"
                            },
                            onBackClick = {
                                currentScreen = "home"
                            }
                        )
                    }
                    "edit2" -> {
                        EditQuizScreen(
                            quizId = 2,
                            onSaveAndBackClick = { updatedQuestions ->
                                quizViewModel.setCustomQuiz(2, updatedQuestions)
                                currentScreen = "home"
                            },
                            onBackClick = {
                                currentScreen = "home"
                            }
                        )
                    }
                }
            }
        }
    }
}
