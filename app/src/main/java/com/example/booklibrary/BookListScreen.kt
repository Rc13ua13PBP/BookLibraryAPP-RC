package com.example.booklibrary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

val Cream = Color(0xFFF0E4B6)      // верхняя панель
val Khaki = Color(0xFFA79A6B)      // текст и иконки на панели, кнопка
val CardBg = Color(0xFFF8F3E3)     // фон карточки
val TextDark = Color(0xFF4A3A22)   // название книги
val WoodBrush = Brush.verticalGradient(
    listOf(Color(0xFFD9A864), Color(0xFFC08545))   // «дерево»
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListScreen(
    onBookClick: (Int) -> Unit = {},
    viewModel: BookListViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Бібліотека книг") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Cream,
                    titleContentColor = Khaki
                )
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .background(WoodBrush)
                .padding(padding)
                .padding(12.dp)
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = viewModel::onQueryChange,
                label = { Text("Пошук за назвою") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = TextDark,
                    unfocusedTextColor = TextDark,
                    cursorColor = TextDark,
                    focusedContainerColor = CardBg,
                    unfocusedContainerColor = CardBg,
                    focusedBorderColor = Khaki,
                    unfocusedBorderColor = Khaki,
                    focusedLabelColor = Khaki,
                    unfocusedLabelColor = Khaki
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.filteredBooks) { book ->
                    // id = позиція в ПОВНОМУ списку, а не у відфільтрованому
                    val id = state.books.indexOf(book)

                    Column {
                        // линия прогресса: белая заливка слева направо
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LinearProgressIndicator(
                                progress = { book.progress / 100f },
                                color = Color.White,
                                trackColor = Color.White.copy(alpha = 0.35f),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(2.dp))
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("${book.progress}%", color = Color.White, style = MaterialTheme.typography.labelSmall)
                        }
                        Spacer(Modifier.height(4.dp))

                        Card(
                            onClick = { onBookClick(id) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = CardBg)
                        ) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(book.title, color = TextDark, style = MaterialTheme.typography.titleMedium)
                                    Text(book.author, color = Color(0xFF7A6A45), style = MaterialTheme.typography.bodyMedium)
                                    Text("${book.description} ${book.status.label}", color = Khaki, style = MaterialTheme.typography.bodySmall)
                                }
                                Spacer(Modifier.width(8.dp))
                                Button(
                                    onClick = { onBookClick(id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Khaki, contentColor = Color.White)
                                ) { Text("Детальніше") }
                            }
                        }
                    }
                }
            }
        }
    }
}