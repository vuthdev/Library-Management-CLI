package model

sealed class ReturnResult {
    object Success : ReturnResult()
    class Error(val message: String) : ReturnResult()
}