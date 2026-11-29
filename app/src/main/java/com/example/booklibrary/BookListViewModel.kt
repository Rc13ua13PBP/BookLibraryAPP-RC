package com.example.booklibrary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.booklibrary.data.BookRepositoryImpl
import com.example.booklibrary.domain.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BookListUiState(
    val books: List<Book> = emptyList(),
    val query: String = "",
    val isLoading: Boolean = false
) {
    val filteredBooks: List<Book>
        get() = books.filter { it.title.contains(query, ignoreCase = true) }
}

class BookListViewModel(
    private val getBooks: GetBooksUseCase = GetBooksUseCase(BookRepositoryImpl())
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookListUiState(isLoading = true))
    val uiState: StateFlow<BookListUiState> = _uiState.asStateFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            val books = getBooks()
            _uiState.update { it.copy(books = books, isLoading = false) }
        }
    }

    fun onQueryChange(newQuery: String) {
        _uiState.update { it.copy(query = newQuery) }
    }
}