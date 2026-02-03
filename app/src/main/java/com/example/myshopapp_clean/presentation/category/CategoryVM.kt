package com.example.myshopapp_clean.presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshopapp_clean.data.repo.ProductRepoImpl
import com.example.myshopapp_clean.domain.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryVM: ViewModel() {
    private val repository = ProductRepoImpl()
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories = _categories.asStateFlow()

    init{
        viewModelScope.launch {
            _categories.value = repository.getCategories()
        }
    }


}