package com.example.booklibrary
    enum class ReadingStatus(val label: String) {
    READING("Читаю"),
    READ("Прочитано")
}

data class Book(
    val title: String,
    val author: String,
    val description: String,
    val status: ReadingStatus,
    val progress: Int          // сколько прочитано, в процентах (0..100)
)
