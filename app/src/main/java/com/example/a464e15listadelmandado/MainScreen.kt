package com.example.a464e15listadelmandado

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a464e15listadelmandado.data.ProductCategory
import com.example.a464e15listadelmandado.data.ProductCategoryInfo
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: SharedViewModel
) {
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val products by viewModel.products.collectAsState()

    // Estado para el diálogo de añadir producto
    var showAddProductDialog by remember { mutableStateOf(false) }
    var newProductName by remember { mutableStateOf("") }
    var showSnackbar by remember { mutableStateOf(false) }
    var snackbarMessage by remember { mutableStateOf("") }

    // Filtrar productos por categoría seleccionada
    val filteredProducts = remember(products, selectedCategory) {
        if (selectedCategory != null) {
            products.filter { it.category == selectedCategory }
        } else {
            emptyList()
        }
    }

    // Snackbar para mostrar mensajes
    if (showSnackbar) {
        LaunchedEffect(showSnackbar) {
            delay(2000)
            showSnackbar = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista del Mandado") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Categorías
            LazyRow(
                modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ProductCategory.values().toList()) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            if (selectedCategory == category) {
                                viewModel.selectCategory(null)
                            } else {
                                viewModel.selectCategory(category)
                            }
                        },
                        label = {
                            Text(
                                ProductCategoryInfo.getDisplayName(category),
                                maxLines = 1
                            )
                        }
                    )
                }
            }

            // Productos de la categoría seleccionada
            if (selectedCategory != null) {
                Text(
                    text = "Productos de ${ProductCategoryInfo.getDisplayName(selectedCategory!!)}",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )

                if (filteredProducts.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "No hay productos en esta categoría",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "¡Añade uno con el botón + !",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(
                            items = filteredProducts,
                            key = { product -> product.id }
                        ) { product ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                elevation = CardDefaults.cardElevation(
                                    defaultElevation = 2.dp
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = product.name,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Checkbox(
                                        checked = product.isSelected,
                                        onCheckedChange = {
                                            viewModel.toggleProductSelection(product.id)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Selecciona una categoría para ver los productos",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            // Botones
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Botón Añadir
                FloatingActionButton(
                    onClick = {
                        if (selectedCategory != null) {
                            showAddProductDialog = true
                            newProductName = ""
                        } else {
                            snackbarMessage = "Primero selecciona una categoría"
                            showSnackbar = true
                        }
                    },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Añadir")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Añadir")
                    }
                }

                // Botón Filtrar
                val selectedCount = remember(products) { viewModel.getSelectedProducts().size }
                FloatingActionButton(
                    onClick = {
                        if (selectedCount > 0) {
                            navController.navigate("filtered_list")
                        } else {
                            snackbarMessage = "Selecciona al menos un producto"
                            showSnackbar = true
                        }
                    },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.FilterAlt, contentDescription = "Filtrar")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Filtrar ${if (selectedCount > 0) "($selectedCount)" else ""}")
                    }
                }
            }

            // Mensaje de Snackbar
            if (showSnackbar) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = snackbarMessage,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }

    // Diálogo para añadir producto
    if (showAddProductDialog && selectedCategory != null) {
        AlertDialog(
            onDismissRequest = {
                showAddProductDialog = false
                newProductName = ""
            },
            title = { Text("Añadir nuevo producto") },
            text = {
                Column {
                    Text(
                        text = "Categoría: ${ProductCategoryInfo.getDisplayName(selectedCategory!!)}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    OutlinedTextField(
                        value = newProductName,
                        onValueChange = { newProductName = it },
                        label = { Text("Nombre del producto") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = newProductName.isNotBlank() && newProductName.length < 3,
                        supportingText = {
                            if (newProductName.isNotBlank() && newProductName.length < 3) {
                                Text("El nombre debe tener al menos 3 caracteres")
                            }
                        }
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newProductName.length >= 3) {
                            viewModel.addProduct(newProductName, selectedCategory!!)
                            snackbarMessage = "✓ Producto añadido: $newProductName"
                            showSnackbar = true
                            showAddProductDialog = false
                            newProductName = ""
                        }
                    },
                    enabled = newProductName.length >= 3
                ) {
                    Text("Añadir")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showAddProductDialog = false
                    newProductName = ""
                }) {
                    Text("Cancelar")
                }
            }
        )
    }
}