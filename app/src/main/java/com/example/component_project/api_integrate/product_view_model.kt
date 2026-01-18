package com.example.component_project.api_integrate

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products =
        MutableStateFlow<ApiResult<ProductResponse>>(ApiResult.Loading)
    private val _state =
        MutableStateFlow<ApiResult<List<CategoryModel>>>(ApiResult.Loading)
    val state = _state.asStateFlow()
    val products = _products.asStateFlow()

    fun loadProducts() {
        viewModelScope.launch {
            _products.value = ApiResult.Loading
            _products.value = repository.getProducts(3)
        }
    }
    fun loadCategories() {
        viewModelScope.launch {
            _state.value = ApiResult.Loading
            _state.value = repository.getCategories()
        }
    }
}

