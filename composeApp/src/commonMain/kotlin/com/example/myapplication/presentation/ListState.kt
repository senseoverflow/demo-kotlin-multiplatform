package com.example.myapplication.presentation

import com.example.myapplication.domain.model.Item

data class ListState(
    val query: String = "",
    val isLoading: Boolean = false,
    val items: List<Item> = emptyList(),
    val error: String? = null
)
