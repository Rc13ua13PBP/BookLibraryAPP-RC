package com.example.booklibrary.domain

import com.example.booklibrary.Book

class GetBooksUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(): List<Book> = repository.getBooks()
}