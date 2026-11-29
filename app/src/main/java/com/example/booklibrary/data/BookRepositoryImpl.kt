package com.example.booklibrary.data

import com.example.booklibrary.Book
import com.example.booklibrary.ReadingStatus
import com.example.booklibrary.domain.BookRepository

class BookRepositoryImpl : BookRepository {

    private val books = listOf(
        Book("Кобзар", "Тарас Шевченко", "Збірка поезій.", ReadingStatus.READ, 100),
        Book("Intermezzo", "Михайло Коцюбинський", "Лірична новела.", ReadingStatus.READ, 100),
        Book("Лісова пісня", "Леся Українка", "Драма-феєрія.", ReadingStatus.READING, 45),
        Book("Тіні забутих предків", "Михайло Коцюбинський", "Повість про Карпати.", ReadingStatus.READING, 15),
        Book("Захар Беркут", "Іван Франко", "Історична повість.", ReadingStatus.READING, 70),
        Book("Маруся", "Григорій Квітка-Основ'яненко", "Сентиментальна повість.", ReadingStatus.READING, 5)
    )

    override suspend fun getBooks(): List<Book> = books
}