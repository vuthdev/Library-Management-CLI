package model

sealed class BorrowResult {
    object Success : BorrowResult()
    data class Error(val message: String) : BorrowResult()
}