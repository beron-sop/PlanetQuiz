package com.example.planetquiz

object QuizData {
    const val KEY_QUESTION = "key_question"
    const val KEY_SELECTION = "key_selection"

    enum class Question { LARGEST, MOST_MOONS, SPINS_SIDE }

    fun correctAnswerOf(q: Question): String = when (q) {
        Question.LARGEST -> "JUPITER"
        Question.MOST_MOONS -> "SATURN"
        Question.SPINS_SIDE -> "URANUS"
    }

    fun explanationOf(q: Question): Int = when (q) {
        Question.LARGEST -> R.string.ex_largest
        Question.MOST_MOONS -> R.string.ex_moons
        Question.SPINS_SIDE -> R.string.ex_side
    }

    fun titleOf(q: Question): Int = when (q) {
        Question.LARGEST -> R.string.q_largest
        Question.MOST_MOONS -> R.string.q_most_moons
        Question.SPINS_SIDE -> R.string.q_spins_side
    }
}
