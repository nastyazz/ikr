package com.example.layeredapp.features.domain

import com.example.layeredapp.features.data.ItemRepository

class GetItemsUseCase(private val repo: ItemRepository) {
    suspend operator fun invoke(): List<Item> {
        return repo.fetchItems().map { dto ->
            Item(dto.id, dto.title, dto.description)
        }
    }
}
