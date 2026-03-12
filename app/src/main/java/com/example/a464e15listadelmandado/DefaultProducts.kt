
package com.example.a464e15listadelmandado.data

data class Product(
    val id: Int,
    val name: String,
    val category: ProductCategory,
    var isSelected: Boolean = false,  // Para seleccionar en pantalla principal
    var isPurchased: Boolean = false   // NUEVO: Para marcar como comprado en la lista
)

enum class ProductCategory {
    FRUTAS_VERDURAS,
    CARNES_PESCADOS,
    LACTEOS_REFRIGERADOS,
    PANADERIA_TORTILLERIA,
    ABARROTES,
    LIMPIEZA_HOGAR,
    HIGIENE_PERSONAL,
    BEBIDAS,
    SNACKS_DULCES,
    MASCOTAS
}

object ProductCategoryInfo {
    fun getDisplayName(category: ProductCategory): String {
        return when (category) {
            ProductCategory.FRUTAS_VERDURAS -> "Frutas y Verduras"
            ProductCategory.CARNES_PESCADOS -> "Carnes y Pescados"
            ProductCategory.LACTEOS_REFRIGERADOS -> "Lácteos y Refrigerados"
            ProductCategory.PANADERIA_TORTILLERIA -> "Panadería y Tortillería"
            ProductCategory.ABARROTES -> "Abarrotes"
            ProductCategory.LIMPIEZA_HOGAR -> "Limpieza del Hogar"
            ProductCategory.HIGIENE_PERSONAL -> "Higiene Personal"
            ProductCategory.BEBIDAS -> "Bebidas"
            ProductCategory.SNACKS_DULCES -> "Snacks y Dulces"
            ProductCategory.MASCOTAS -> "Mascotas"
        }
    }

    fun getIcon(category: ProductCategory): Int {
        return when (category) {
            ProductCategory.FRUTAS_VERDURAS -> android.R.drawable.ic_menu_gallery
            ProductCategory.CARNES_PESCADOS -> android.R.drawable.ic_menu_edit
            ProductCategory.LACTEOS_REFRIGERADOS -> android.R.drawable.ic_menu_camera
            ProductCategory.PANADERIA_TORTILLERIA -> android.R.drawable.ic_menu_report_image
            ProductCategory.ABARROTES -> android.R.drawable.ic_menu_save
            ProductCategory.LIMPIEZA_HOGAR -> android.R.drawable.ic_menu_delete
            ProductCategory.HIGIENE_PERSONAL -> android.R.drawable.ic_menu_myplaces
            ProductCategory.BEBIDAS -> android.R.drawable.ic_menu_week
            ProductCategory.SNACKS_DULCES -> android.R.drawable.ic_menu_today
            ProductCategory.MASCOTAS -> android.R.drawable.ic_menu_help
        }
    }
}

object DefaultProducts {
    val products = listOf(
        // Frutas y Verduras
        Product(1, "Manzanas", ProductCategory.FRUTAS_VERDURAS),
        Product(2, "Plátanos", ProductCategory.FRUTAS_VERDURAS),
        Product(3, "Zanahorias", ProductCategory.FRUTAS_VERDURAS),
        Product(4, "Lechuga", ProductCategory.FRUTAS_VERDURAS),
        Product(5, "Jitomates", ProductCategory.FRUTAS_VERDURAS),
        Product(6, "Cebollas", ProductCategory.FRUTAS_VERDURAS),

        // Carnes y Pescados
        Product(7, "Pechuga de pollo", ProductCategory.CARNES_PESCADOS),
        Product(8, "Carne molida", ProductCategory.CARNES_PESCADOS),
        Product(9, "Filete de pescado", ProductCategory.CARNES_PESCADOS),
        Product(10, "Costillas de cerdo", ProductCategory.CARNES_PESCADOS),

        // Lácteos y Refrigerados
        Product(11, "Leche", ProductCategory.LACTEOS_REFRIGERADOS),
        Product(12, "Queso panela", ProductCategory.LACTEOS_REFRIGERADOS),
        Product(13, "Yogurt", ProductCategory.LACTEOS_REFRIGERADOS),
        Product(14, "Huevos", ProductCategory.LACTEOS_REFRIGERADOS),
        Product(15, "Mantequilla", ProductCategory.LACTEOS_REFRIGERADOS),

        // Panadería y Tortillería
        Product(16, "Pan de caja", ProductCategory.PANADERIA_TORTILLERIA),
        Product(17, "Tortillas de maíz", ProductCategory.PANADERIA_TORTILLERIA),
        Product(18, "Bolillo", ProductCategory.PANADERIA_TORTILLERIA),
        Product(19, "Pan dulce", ProductCategory.PANADERIA_TORTILLERIA),

        // Abarrotes
        Product(20, "Arroz", ProductCategory.ABARROTES),
        Product(21, "Frijoles", ProductCategory.ABARROTES),
        Product(22, "Aceite", ProductCategory.ABARROTES),
        Product(23, "Sal", ProductCategory.ABARROTES),
        Product(24, "Azúcar", ProductCategory.ABARROTES),

        // Limpieza del Hogar
        Product(25, "Jabón para trastes", ProductCategory.LIMPIEZA_HOGAR),
        Product(26, "Cloro", ProductCategory.LIMPIEZA_HOGAR),
        Product(27, "Detergente", ProductCategory.LIMPIEZA_HOGAR),
        Product(28, "Trapeador", ProductCategory.LIMPIEZA_HOGAR),

        // Higiene Personal
        Product(29, "Jabón de baño", ProductCategory.HIGIENE_PERSONAL),
        Product(30, "Shampoo", ProductCategory.HIGIENE_PERSONAL),
        Product(31, "Pasta dental", ProductCategory.HIGIENE_PERSONAL),
        Product(32, "Papel higiénico", ProductCategory.HIGIENE_PERSONAL),

        // Bebidas
        Product(33, "Agua", ProductCategory.BEBIDAS),
        Product(34, "Refresco", ProductCategory.BEBIDAS),
        Product(35, "Jugo de naranja", ProductCategory.BEBIDAS),
        Product(36, "Café", ProductCategory.BEBIDAS),

        // Snacks y Dulces
        Product(37, "Papas fritas", ProductCategory.SNACKS_DULCES),
        Product(38, "Chocolate", ProductCategory.SNACKS_DULCES),
        Product(39, "Galletas", ProductCategory.SNACKS_DULCES),
        Product(40, "Paletas", ProductCategory.SNACKS_DULCES),

        // Mascotas
        Product(41, "Croquetas para perro", ProductCategory.MASCOTAS),
        Product(42, "Arena para gato", ProductCategory.MASCOTAS),
        Product(43, "Snacks para mascotas", ProductCategory.MASCOTAS),
    )
}