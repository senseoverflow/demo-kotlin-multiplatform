package com.example.myapplication.presentation

import com.example.myapplication.domain.usecase.SearchItemsUseCase
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class ListViewModel(
    private val searchItems: SearchItemsUseCase
) {
    private val job = SupervisorJob()
    private val scope = CoroutineScope(Dispatchers.Default + job)

    private val _state = MutableStateFlow(ListState(isLoading = true))
    val state: StateFlow<ListState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun onSearchChange(query: String) {
        _state.value = _state.value.copy(query = query)
        refresh()
    }

    private fun refresh() {
        scope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val items = searchItems(_state.value.query)
                _state.value = _state.value.copy(isLoading = false, items = items)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}
