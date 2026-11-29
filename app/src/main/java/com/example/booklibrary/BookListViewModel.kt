package com.example.booklibrary

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class BookListUiState(
    val books: List<Book> = emptyList(),
    val query: String = "",
    val isLoading: Boolean = false
) {
    val filteredBooks: List<Book>
        get() = books.filter { it.title.contains(query, ignoreCase = true) }
}

class BookListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BookListUiState(books = initialBooks()))
    val uiState: StateFlow<BookListUiState> = _uiState.asStateFlow()

    fun onQueryChange(newQuery: String) {
        _uiState.update { it.copy(query = newQuery) }
    }

    private fun initialBooks() = listOf(
        Book("Кобзар", "Тарас Шевченко", "Збірка поезій.", ReadingStatus.READ, 100),
        Book("Intermezzo", "Михайло Коцюбинський", "Лірична новела.", ReadingStatus.READ, 100),
        Book("Лісова пісня", "Леся Українка", "Драма-феєрія.", ReadingStatus.READING, 45),
        Book("Тіні забутих предків", "Михайло Коцюбинський", "Повість про Карпати.", ReadingStatus.READING, 15),
        Book("Захар Беркут", "Іван Франко", "Історична повість.", ReadingStatus.READING, 70),
        Book("Маруся", "Григорій Квітка-Основ'яненко", "Сентиментальна повість.", ReadingStatus.READING, 5)
    )
}