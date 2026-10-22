package com.example.thequiz.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thequiz.model.Question
import com.example.thequiz.model.QuizDataSource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditQuizScreen(
    quizId: Int,
    onSaveAndBackClick: (List<Question>) -> Unit,
    onBackClick: () -> Unit
) {
    val initialQuestions = remember(quizId) {
        QuizDataSource.getQuiz(quizId).map { it.copy(options = it.options.toList()) }
    }
    var questionsList by remember { mutableStateOf(initialQuestions) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Editar Quiz $quizId",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Text(
                            text = "←",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 8.dp,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val newId = (questionsList.maxOfOrNull { it.id } ?: 0) + 1
                            val newQuestion = Question(
                                id = newId,
                                statement = "Nueva pregunta",
                                options = listOf("Opcion A", "Opcion B", "Opcion C", "Opcion D"),
                                correctAnswerIndex = 0,
                                explanation = "Explicacion de la pregunta"
                            )
                            questionsList = questionsList + newQuestion
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text(
                            text = "+ Agregar Pregunta",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Button(
                        onClick = {
                            onSaveAndBackClick(questionsList)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text(
                            text = "💾 Guardar",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(questionsList) { index, question ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Pregunta ${index + 1}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.primary
                            )

                            if (questionsList.size > 1) {
                                IconButton(
                                    onClick = {
                                        questionsList = questionsList.filterIndexed { i, _ -> i != index }
                                    }
                                ) {
                                    Text(
                                        text = "🗑️",
                                        fontSize = 18.sp
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = question.statement,
                            onValueChange = { newStatement ->
                                questionsList = questionsList.mapIndexed { i, q ->
                                    if (i == index) q.copy(statement = newStatement) else q
                                }
                            },
                            label = { Text("Enunciado de la pregunta") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Text(
                            text = "Opciones y Respuesta Correcta:",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        question.options.forEachIndexed { optIndex, optionText ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = question.correctAnswerIndex == optIndex,
                                    onClick = {
                                        questionsList = questionsList.mapIndexed { i, q ->
                                            if (i == index) q.copy(correctAnswerIndex = optIndex) else q
                                        }
                                    }
                                )
                                OutlinedTextField(
                                    value = optionText,
                                    onValueChange = { newOptText ->
                                        val updatedOptions = question.options.toMutableList()
                                        updatedOptions[optIndex] = newOptText
                                        questionsList = questionsList.mapIndexed { i, q ->
                                            if (i == index) q.copy(options = updatedOptions) else q
                                        }
                                    },
                                    label = { Text("Opcion ${listOf("A", "B", "C", "D").getOrElse(optIndex) { "${optIndex + 1}" }}") },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp)
                                )
                            }
                        }

                        OutlinedTextField(
                            value = question.explanation,
                            onValueChange = { newExplanation ->
                                questionsList = questionsList.mapIndexed { i, q ->
                                    if (i == index) q.copy(explanation = newExplanation) else q
                                }
                            },
                            label = { Text("Explicacion de la respuesta") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }
        }
    }
}
