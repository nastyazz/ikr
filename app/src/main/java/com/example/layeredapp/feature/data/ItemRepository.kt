package com.example.layeredapp.features.data

interface ItemRepository {
    suspend fun fetchItems(): List<ItemDto>
    suspend fun fetchItemById(id: Int): ItemDto?
}
