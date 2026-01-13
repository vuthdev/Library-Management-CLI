package service

import model.Book
import model.BorrowRecord
import model.BorrowResult
import model.ReturnResult
import model.User
import java.time.LocalDate

class LibraryService {
    private val books = mutableListOf<Book>()
    private var borrowRecord = mutableListOf<BorrowRecord>()
    private val users = mutableListOf<User>()

    fun addUser(user: User) {
        users.add(user)
    }

    fun getAllUsers(): MutableList<User> {
        return users.toMutableList()
    }

    fun addBook(book: Book) {
        books.add(book)
    }

    fun getAllBooks(): MutableList<Book> {
        return books.toMutableList()
    }

    fun borrowBook(bookId: Int, userId: Int): BorrowResult {
        users.find { it.id == userId } ?: return BorrowResult.Error("User not found")
        val activeBorrows = borrowRecord.count() {
            it.userId == userId && it.returnDate == null
        }

        if (activeBorrows > 3) {
            return BorrowResult.Error("You can't borrow more than 3 books!")
        }

        val book = books.find { it.id == bookId && it.isAvailable } ?: return BorrowResult.Error("Book not found")

        book.isAvailable = false

        val record = BorrowRecord(
            bookId = bookId,
            userId = userId,
            borrowDate = LocalDate.now(),
        )
        borrowRecord.add(record)

        return BorrowResult.Success
    }

    fun returnBook(bookId: Int, userId: Int): ReturnResult {
        users.find { it.id == userId } ?: return ReturnResult.Error("User not found")
        val book = books.find { it.id == bookId } ?: return ReturnResult.Error("Book not found")

        val record = borrowRecord.find {
            it.bookId == bookId && it.userId == userId && it.returnDate == null
        } ?: return ReturnResult.Error("Record not found")
        record.returnDate = LocalDate.now()
        book.isAvailable = true
        return ReturnResult.Success
    }

    fun listAllUsers(): String {
        return users.joinToString("\n") { "${it.id}. ${it.name}" }
    }

    fun listAllBooks(): String {
        return books.joinToString("\n") { "${it.id}. ${it.title} By ${it.author}" }
    }

    fun listAllAvailableBooks(): String {
        return books.filter { it.isAvailable }.joinToString("\n") { "${it.id}. ${it.title} By ${it.author}" }
    }

    fun listAllBorrowBooks(): String {
        return borrowRecord.filter { it.returnDate == null}.joinToString("\n") { record ->
            val book = books.find { it.id == record.bookId }
            val user = users.find { it.id == record.userId }
            "${record.bookId}. ${book?.title} borrowed by ${ user?.name } on ${ record.borrowDate }"
        }
    }
}