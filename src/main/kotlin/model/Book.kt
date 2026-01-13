package model

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val category: Category,
    var isAvailable: Boolean = true,
)