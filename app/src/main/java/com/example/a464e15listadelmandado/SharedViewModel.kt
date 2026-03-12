package com.example.a464e15listadelmandado

import androidx.lifecycle.ViewModel
import com.example.a464e15listadelmandado.data.DefaultProducts
import com.example.a464e15listadelmandado.data.Product
import com.example.a464e15listadelmandado.data.ProductCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SharedViewModel : ViewModel() {
    private val _products = MutableStateFlow(DefaultProducts.products.toMutableList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _selectedCategory = MutableStateFlow<ProductCategory?>(null)
    val selectedCategory: StateFlow<ProductCategory?> = _selectedCategory.asStateFlow()

    // Contador para IDs de nuevos productos
    private var nextId = DefaultProducts.products.size + 1

    fun selectCategory(category: ProductCategory?) {
        _selectedCategory.value = category
    }

    fun toggleProductSelection(productId: Int) {
        _products.update { currentProducts ->
            currentProducts.map { product ->
                if (product.id == productId) {
                    product.copy(isSelected = !product.isSelected)
                } else {
                    product
                }
            }.toMutableList()
        }
    }

    fun toggleProductPurchased(productId: Int) {
        _products.update { currentProducts ->
            currentProducts.map { product ->
                if (product.id == productId) {
                    product.copy(isPurchased = !product.isPurchased)
                } else {
                    product
                }
            }.toMutableList()
        }
    }

    fun addProduct(name: String, category: ProductCategory) {
        val newProduct = Product(
            id = nextId,
            name = name,
            category = category,
            isSelected = false,
            isPurchased = false
        )

        _products.update { currentProducts ->
            (currentProducts + newProduct).toMutableList()
        }

        // Incrementar el ID para el siguiente producto
        nextId++
    }

    fun getProductsByCategory(category: ProductCategory): List<Product> {
        return _products.value.filter { it.category == category }
    }

    fun getSelectedProducts(): List<Product> {
        return _products.value.filter { it.isSelected }
    }

    fun clearSelections() {
        _products.update { currentProducts ->
            currentProducts.map { product ->
                product.copy(isSelected = false, isPurchased = false)
            }.toMutableList()
        }
    }

    fun clearPurchased() {
        _products.update { currentProducts ->
            currentProducts.map { product ->
                if (product.isPurchased) {
                    product.copy(isPurchased = false)
                } else {
                    product
                }
            }.toMutableList()
        }
    }

    fun getPurchaseStats(): Pair<Int, Int> {
        val selected = getSelectedProducts()
        val purchased = selected.count { it.isPurchased }
        return Pair(purchased, selected.size)
    }
}