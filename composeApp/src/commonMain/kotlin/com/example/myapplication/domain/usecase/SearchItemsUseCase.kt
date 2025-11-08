package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.Item
import com.example.myapplication.domain.repo.ItemRepository

class SearchItemsUseCase(private val repo: ItemRepository) {
    suspend operator fun invoke(query: String): List<Item> {
        val q = query.trim().lowercase()
        val all = repo.fetchAll()
        if (q.isEmpty()) return all
        return all.filter { it.name.lowercase().contains(q) }
    }
}
