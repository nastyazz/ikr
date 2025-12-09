package com.example.layeredapp.features.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ItemsScreen(vm: ItemsViewModel) {
    val state by vm.state.collectAsState()

    when (val s = state) {
        is UiState.Loading -> CircularProgressIndicator(modifier = Modifier.padding(24.dp))
        is UiState.Error -> Text("Ошибка: ${s.message}", modifier = Modifier.padding(24.dp))
        is UiState.Success ->
            LazyColumn {
                items(s.items) { item ->
                    Card(modifier = Modifier.padding(8.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            Text(item.description, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
    }
}
