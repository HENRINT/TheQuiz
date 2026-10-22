package com.example.thequiz.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.thequiz.model.Question
import com.example.thequiz.model.QuizDataSource
import com.example.thequiz.ui.state.QuizUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private val userAnswers = mutableMapOf<Int, Int>()
    private var currentQuizId: Int = 1

    init {
        loadQuiz(1)
    }

    fun loadQuiz(quizId: Int) {
        currentQuizId = quizId
        userAnswers.clear()
        val questions = QuizDataSource.getQuiz(quizId)
        _uiState.update {
            QuizUiState(questions = questions)
        }
    }

    fun updateQuestion(quizId: Int, index: Int, updatedQuestion: Question) {
        QuizDataSource.updateQuestion(quizId, index, updatedQuestion)
        if (quizId == currentQuizId) {
            val updatedQuestions = QuizDataSource.getQuiz(quizId)
            _uiState.update { currentState ->
                currentState.copy(questions = updatedQuestions)
            }
        }
    }

    fun addQuestion(quizId: Int, newQuestion: Question) {
        QuizDataSource.addQuestion(quizId, newQuestion)
        if (quizId == currentQuizId) {
            val updatedQuestions = QuizDataSource.getQuiz(quizId)
            _uiState.update { currentState ->
                currentState.copy(questions = updatedQuestions)
            }
        }
    }

    fun removeQuestion(quizId: Int, index: Int) {
        QuizDataSource.removeQuestion(quizId, index)
        if (quizId == currentQuizId) {
            val updatedQuestions = QuizDataSource.getQuiz(quizId)
            _uiState.update { currentState ->
                currentState.copy(questions = updatedQuestions)
            }
        }
    }

    fun setCustomQuiz(quizId: Int, questions: List<Question>) {
        QuizDataSource.setQuizList(quizId, questions)
        loadQuiz(quizId)
    }

    fun onOptionSelected(optionIndex: Int) {
        _uiState.update { currentState ->
            currentState.copy(selectedOptionIndex = optionIndex)
        }
    }

    fun submitAnswer() {
        val currentState = _uiState.value
        val selected = currentState.selectedOptionIndex ?: return

        userAnswers[currentState.currentQuestionIndex] = selected

        if (currentState.currentQuestionIndex < currentState.questions.size - 1) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedOptionIndex = null
                )
            }
        } else {
            var finalScore = 0
            currentState.questions.forEachIndexed { index, question ->
                if (userAnswers[index] == question.correctAnswerIndex) {
                    finalScore++
                }
            }

            _uiState.update {
                it.copy(
                    score = finalScore,
                    isQuizFinished = true,
                    selectedOptionIndex = null
                )
            }
        }
    }

    fun resetQuiz() {
        userAnswers.clear()
        _uiState.update {
            QuizUiState(questions = QuizDataSource.getQuiz(currentQuizId))
        }
    }
}
