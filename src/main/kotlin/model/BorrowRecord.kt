package model

import java.time.LocalDate

data class BorrowRecord(
    val bookId: Int,
    val userId: Int,
    val borrowDate: LocalDate,
    val dueDate: LocalDate = LocalDate.now().plusDays(15),
    var returnDate: LocalDate? = null,
)