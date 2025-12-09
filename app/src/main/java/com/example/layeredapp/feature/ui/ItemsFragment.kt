package com.example.layeredapp.features.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.layeredapp.features.data.FakeItemRepository
import com.example.layeredapp.features.domain.GetItemByIdUseCase
import com.example.layeredapp.features.domain.GetItemsUseCase

class ItemsFragment : Fragment() {

    private val viewModel: ItemsViewModel by lazy {
        ViewModelProvider(this, ItemsViewModelFactory())[ItemsViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Создаём ComposeView и помещаем Composable контент
        return ComposeView(requireContext()).apply {
            setContent {
                ItemsScreenFragment(viewModel)  // <- Переименовано, чтобы убрать конфликт
            }
        }
    }
}

@Composable
fun ItemsScreenFragment(vm: ItemsViewModel) {
    // Подписка на state
    val state by vm.state.collectAsState()

    when (val uiState = state) {
        is UiState.Loading -> {
            Column(modifier = Modifier.padding(24.dp)) {
                CircularProgressIndicator()
            }
        }
        is UiState.Success -> {
            ItemsList(uiState.items)
        }
        is UiState.Error -> {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Ошибка: ${uiState.message}")
            }
        }
    }
}

@Composable
fun ItemsList(items: List<com.example.layeredapp.features.domain.Item>) {
    LazyColumn {
        items(items) { item ->
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ID: ${item.id}")
                Text("Title: ${item.title}")
                Text("Description: ${item.description}")
            }
        }
    }
}

class ItemsViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = FakeItemRepository()
        val getItemsUseCase = GetItemsUseCase(repo)
        val getItemByIdUseCase = GetItemByIdUseCase(repo)
        return ItemsViewModel(getItemsUseCase, getItemByIdUseCase) as T
    }
}
