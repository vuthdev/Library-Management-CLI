package model

import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class BorrowRecord(
    val bookId: Int,
    val userId: Int,
    val borrowDate: String,
    val dueDate: String = LocalDate.now().plusDays(15).toString(),
    var returnDate: String? = null,
)