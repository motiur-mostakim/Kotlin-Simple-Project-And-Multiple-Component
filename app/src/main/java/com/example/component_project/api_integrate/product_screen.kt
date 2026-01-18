package com.example.component_project.api_integrate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun ProductScreen(
    viewModel: ProductViewModel = viewModel(),
) {
    val state by viewModel.products.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadProducts()
    }

    Scaffold { padding ->
        when (state) {
            is ApiResult.Loading -> {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()){
                    CircularProgressIndicator()
                }
            }

            is ApiResult.Success -> {
                val data = (state as ApiResult.Success).data
                LazyColumn(modifier = Modifier.padding(padding)) {
                    items(data.products) { product ->
                        ProductCard(product = product)
                    }
                }
            }

            is ApiResult.Error -> {
                Text((state as ApiResult.Error).message)
            }
        }
    }
}

