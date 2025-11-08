package com.example.myapplication.data

import com.example.myapplication.domain.repo.ItemRepository
import com.example.myapplication.domain.model.Item
import kotlinx.coroutines.delay

class InMemoryItemRepository : ItemRepository {
    private val seed = listOf(
        Item("1", "Roma", "Italia"),
        Item("2", "Milano", "Italia"),
        Item("3", "Napoli", "Italia"),
        Item("4", "Torino", "Italia"),
        Item("5", "Bologna", "Italia"),
        Item("6", "Firenze", "Italia")
    )

    override suspend fun fetchAll(): List<Item> {
        delay(200)
        return seed
    }
}
