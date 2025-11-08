package com.example.myapplication.domain.repo

import com.example.myapplication.domain.model.Item

interface ItemRepository {
    suspend fun fetchAll(): List<Item>
}
