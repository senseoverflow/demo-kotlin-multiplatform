package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.InMemoryItemRepository
import com.example.myapplication.domain.usecase.SearchItemsUseCase
import com.example.myapplication.presentation.ListViewModel

@Composable
fun App() {
    val vm = remember { ListViewModel(SearchItemsUseCase(InMemoryItemRepository())) }
    val state by vm.state.collectAsState()

    MaterialTheme {
        Scaffold(
            contentWindowInsets = WindowInsets.safeContent // 👈 RESPECT SAFE AREA
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)   // 👈 APPLY SAFE AREA INSETS
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = { vm.onSearchChange(it) },
                    label = { Text("Cerca") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))

                if (state.isLoading) {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                }

                LazyColumn(Modifier.fillMaxSize()) {
                    items(state.items) { item ->
                        ListItem(
                            headlineContent = { Text(item.name) },
                            supportingContent = { item.subtitle?.let { Text(it) } }
                        )
                        Divider()
                    }
                }
            }
        }
    }
}
