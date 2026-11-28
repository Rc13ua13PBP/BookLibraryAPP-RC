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

val sampleBooks = listOf(
    Book("Кобзар", "Тарас Шевченко", "Збірка поезій.", ReadingStatus.READ, 100),
    Book("Intermezzo", "Михайло Коцюбинський", "Лірична новела.", ReadingStatus.READ, 100),
    Book("Лісова пісня", "Леся Українка", "Драма-феєрія.", ReadingStatus.READING, 45),
    Book("Тіні забутих предків", "Михайло Коцюбинський", "Повість про Карпати.", ReadingStatus.READING, 15),
    Book("Захар Беркут", "Іван Франко", "Історична повість.", ReadingStatus.READING, 70),
    Book("Маруся", "Григорій Квітка-Основ'яненко", "Сентиментальна повість.", ReadingStatus.READING, 5)
)