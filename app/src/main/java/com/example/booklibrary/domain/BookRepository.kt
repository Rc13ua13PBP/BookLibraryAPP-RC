package com.example.booklibrary.domain

import com.example.booklibrary.Book

interface BookRepository {
    suspend fun getBooks(): List<Book>
}