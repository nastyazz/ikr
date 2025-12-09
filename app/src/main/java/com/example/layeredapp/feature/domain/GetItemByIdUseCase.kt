package com.example.layeredapp.features.domain

import com.example.layeredapp.features.data.ItemRepository

class GetItemByIdUseCase(private val repo: ItemRepository) {
    suspend operator fun invoke(id: Int): Item? {
        return repo.fetchItemById(id)?.let { dto ->
            Item(dto.id, dto.title, dto.description)
        }
    }
}
