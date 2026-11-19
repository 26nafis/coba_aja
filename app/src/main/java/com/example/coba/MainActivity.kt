package com.example.coba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coba.ui.theme.CobaTheme

// 1. Data Model
data class DummyItem(
    val id: Int,
    val title: String,
    val description: String
)

// 2. Dummy Data Provider
val dummyData = listOf(
    DummyItem(1, "Item Pertama", "Ini adalah deskripsi untuk item pertama."),
    DummyItem(2, "Item Kedua", "Ini adalah deskripsi untuk item kedua."),
    DummyItem(3, "Item Ketiga", "Ini adalah deskripsi untuk item ketiga."),
    DummyItem(4, "Item Keempat", "Ini adalah deskripsi untuk item keempat."),
    DummyItem(5, "Item Kelima", "Ini adalah deskripsi untuk item kelima."),
    DummyItem(6, "Item Keenam", "Ini adalah deskripsi untuk item keenam."),
    DummyItem(7, "Item Ketujuh", "Ini adalah deskripsi untuk item ketujuh."),
    DummyItem(8, "Item Kedelapan", "Ini adalah deskripsi untuk item kedelapan."),
    DummyItem(9, "Item Kesembilan", "Ini adalah deskripsi untuk item kesembilan."),
    DummyItem(10, "Item Kesepuluh", "Ini adalah deskripsi untuk item kesepuluh.")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CobaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ItemList(
                        items = dummyData,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ItemList(items: List<DummyItem>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                text = "Daftar Data Dummy",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        items(items) { item ->
            ItemCard(item)
        }
    }
}

@Composable
fun ItemCard(item: DummyItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemListPreview() {
    CobaTheme {
        ItemList(dummyData)
    }
}