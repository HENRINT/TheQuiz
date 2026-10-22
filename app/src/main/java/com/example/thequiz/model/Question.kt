package com.example.thequiz.model

data class Question(
    val id: Int,
    val statement: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

object QuizDataSource {
    private val _quiz1 = mutableListOf(
        Question(
            id = 1,
            statement = "¿Que componente en Jetpack Compose se utiliza para crear una lista desplazable verticalmente?",
            options = listOf("Column", "Row", "LazyColumn", "Box"),
            correctAnswerIndex = 2,
            explanation = "LazyColumn es el componente optimizado para listas largas verticales."
        ),
        Question(
            id = 2,
            statement = "¿En que lenguaje esta basado principalmente el desarrollo nativo moderno con Jetpack Compose?",
            options = listOf("Java", "Kotlin", "Swift", "C++"),
            correctAnswerIndex = 1,
            explanation = "Kotlin es el lenguaje oficial y recomendado por Google para Android."
        ),
        Question(
            id = 3,
            statement = "¿Que etiqueta HTML5 se utiliza semanticamente para la cabecera principal de una pagina web?",
            options = listOf("<footer>", "<section>", "<header>", "<div/>"),
            correctAnswerIndex = 2,
            explanation = "La etiqueta <header> define un contenedor para contenido introductorio o de navegacion."
        ),
        Question(
            id = 4,
            statement = "¿Que operador logico en SQL se utiliza para filtrar registros con multiples condiciones obligatorias?",
            options = listOf("OR", "NOT", "AND", "LIKE"),
            correctAnswerIndex = 2,
            explanation = "AND requiere que todas las condiciones especificadas sean verdaderas."
        ),
        Question(
            id = 5,
            statement = "¿Que estructura de datos opera bajo el principio LIFO (Last In, First Out)?",
            options = listOf("Cola (Queue)", "Pila (Stack)", "Arbol Binario", "Tabla Hash"),
            correctAnswerIndex = 1,
            explanation = "Una pila (Stack) almacena elementos donde el ultimo en entrar es el primero en salir."
        )
    )

    private val _quiz2 = mutableListOf(
        Question(
            id = 1,
            statement = "¿Cual es el proposito principal del hook useEffect en React?",
            options = listOf("Crear estado mutable", "Memorizar valores computados", "Realizar efectos secundarios tras el renderizado", "Renderizar condicionalmente"),
            correctAnswerIndex = 2,
            explanation = "useEffect permite ejecutar logica asincrona o efectos secundarios despues de renderizar."
        ),
        Question(
            id = 2,
            statement = "¿Que metodo de los arreglos en JavaScript crea un nuevo arreglo con los resultados?",
            options = listOf("forEach()", "map()", "push()", "sort()"),
            correctAnswerIndex = 1,
            explanation = "map() transforma cada elemento y devuelve un nuevo arreglo."
        ),
        Question(
            id = 3,
            statement = "¿Que patron arquitectonico exige el uso de StateFlow y flujos unidireccionales (UDF)?",
            options = listOf("MVC", "MVP", "MVVM", "Singleton"),
            correctAnswerIndex = 2,
            explanation = "MVVM se alinea perfectamente con StateFlow y UDF en Android moderno."
        ),
        Question(
            id = 4,
            statement = "¿Que funcion cumple el DataStore en una aplicacion Android moderna?",
            options = listOf("Reemplazar completamente a Firebase", "Almacenar pares clave-valor de forma asincrona y segura", "Renderizar elementos graficos en XML", "Consumir APIs REST externas"),
            correctAnswerIndex = 1,
            explanation = "DataStore es la solucion moderna basada en Corrutinas para persistencia local ligera."
        ),
        Question(
            id = 5,
            statement = "¿Cual es la principal ventaja de utilizar State Hoisting en Jetpack Compose?",
            options = listOf("Hacer componentes reutilizables y sin estado (stateless)", "Acelerar la conexion a bases de datos relacionales", "Evitar el uso de corrutinas", "Compilar mas rapido en Gradle"),
            correctAnswerIndex = 0,
            explanation = "El levantamiento de estados separa la logica de la UI haciendola stateless y testeable."
        )
    )

    val quiz1: List<Question>
        get() = _quiz1.toList()

    val quiz2: List<Question>
        get() = _quiz2.toList()

    fun getQuiz(quizId: Int): List<Question> {
        return when (quizId) {
            1 -> quiz1
            2 -> quiz2
            else -> quiz1
        }
    }

    fun updateQuestion(quizId: Int, index: Int, updatedQuestion: Question) {
        val targetList = when (quizId) {
            1 -> _quiz1
            2 -> _quiz2
            else -> return
        }
        if (index in targetList.indices) {
            targetList[index] = updatedQuestion
        }
    }

    fun addQuestion(quizId: Int, question: Question) {
        val targetList = when (quizId) {
            1 -> _quiz1
            2 -> _quiz2
            else -> return
        }
        targetList.add(question)
    }

    fun removeQuestion(quizId: Int, index: Int) {
        val targetList = when (quizId) {
            1 -> _quiz1
            2 -> _quiz2
            else -> return
        }
        if (index in targetList.indices) {
            targetList.removeAt(index)
        }
    }

    fun setQuizList(quizId: Int, questions: List<Question>) {
        val targetList = when (quizId) {
            1 -> _quiz1
            2 -> _quiz2
            else -> return
        }
        targetList.clear()
        targetList.addAll(questions)
    }
}
