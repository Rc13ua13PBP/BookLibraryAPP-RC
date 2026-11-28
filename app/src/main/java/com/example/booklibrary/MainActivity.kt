package com.example.booklibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.booklibrary.ui.theme.ПрактичнаРобота2БровинськийМ23пр2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ПрактичнаРобота2БровинськийМ23пр2Theme {
                BookListScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookListScreenPreview() {
    ПрактичнаРобота2БровинськийМ23пр2Theme {
        BookListScreen()
    }
}