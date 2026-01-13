package service

import kotlinx.serialization.json.Json
import model.Book
import model.BorrowRecord
import model.BorrowResult
import model.ReturnResult
import model.User
import java.io.File
import java.time.LocalDate

class LibraryService {
    val bookFile = "books.json"
    val borrowFile = "borrows.json"
    val userFile = "users.json"

    inline fun <reified T> saveToFile(items: List<T>, fileName: String) {
        val jsonString = Json.encodeToString(items)
        val file = File(fileName)
        if (!file.exists()) {
            file.createNewFile()
        }
        file.writeText(jsonString)
    }

    inline fun <reified T> loadFromFile(fileName: String): List<T> {
        val file = File(fileName)
        if(!file.exists()) {
            file.createNewFile()
            file.writeText("[]")
            return emptyList()
        }
        val jsonString = file.readText()
        return Json.decodeFromString(jsonString)
    }

    fun addUser(user: User) {
        val users = getAllUsers()
        users.add(user)
        saveToFile<User>(users, userFile)
    }

    fun addBook(book: Book) {
        val books = getAllBooks()
        books.add(book)
        saveToFile<Book>(books, fileName = bookFile)
    }

    fun getAllUsers(): MutableList<User> {
        val user = loadFromFile<User>(userFile)
        return user.toMutableList()
    }

    fun getAllBooks(): MutableList<Book> {
        val book = loadFromFile<Book>(fileName = bookFile)
        return book.toMutableList()
    }

    fun getAllBorrowBooks(): MutableList<BorrowRecord> {
        val borrowBooks = loadFromFile<BorrowRecord>(borrowFile)
        return borrowBooks.toMutableList()
    }

    fun borrowBook(bookId: Int, userId: Int): BorrowResult {
        val user = getAllUsers()
        val book = getAllBooks()
        val borrowBooks = getAllBorrowBooks()

        user.find { it.id == userId } ?: return BorrowResult.Error("User not found")
        val activeBorrows = borrowBooks.count {
            it.userId == userId && it.returnDate == null
        }

        if (activeBorrows > 3) {
            return BorrowResult.Error("You can't borrow more than 3 books!")
        }

        val foundBook = book.find { it.id == bookId && it.isAvailable } ?: return BorrowResult.Error("Book not found")
        foundBook.isAvailable = false
        saveToFile<Book>(book, fileName = bookFile)

        val record = BorrowRecord(
            bookId = bookId,
            userId = userId,
            borrowDate = LocalDate.now().toString(),
        )
        borrowBooks.add(record)
        saveToFile<BorrowRecord>(borrowBooks, fileName = borrowFile)

        return BorrowResult.Success
    }

    fun returnBook(bookId: Int, userId: Int): ReturnResult {
        val user = getAllUsers()
        user.find { it.id == userId } ?: return ReturnResult.Error("User not found")
        val book = getAllBooks()
        val books = book.find { it.id == bookId } ?: return ReturnResult.Error("Book not found")

        val borrowRecords = getAllBorrowBooks()
        val record = borrowRecords.find {
            it.bookId == bookId && it.userId == userId && it.returnDate == null
        } ?: return ReturnResult.Error("Record not found")
        record.returnDate = LocalDate.now().toString()
        books.isAvailable = true
        saveToFile<Book>(book, fileName = bookFile)
        saveToFile<BorrowRecord>(borrowRecords, fileName = borrowFile)
        return ReturnResult.Success
    }

    fun listAllUsers(): String {
        val user = getAllUsers()
        return user.joinToString("\n") { "${it.id}. ${it.name}" }
    }

    fun listAllBooks(): String {
        val book = getAllBooks()
        return book.joinToString("\n") { "${it.id}. ${it.title} By ${it.author} ${if(it.isAvailable) "is Available" else "is not Available"}" }
    }

    fun listAllAvailableBooks(): String {
        val book = getAllBooks()
        return book.filter { it.isAvailable }.joinToString("\n") { "${it.id}. ${it.title} By ${it.author}" }
    }

    fun listAllBorrowBooks(): String {
        val borrowRecords = getAllBorrowBooks()
        val user = getAllUsers()
        val book = getAllBooks()
        return borrowRecords.filter { it.returnDate == null}.joinToString("\n") { record ->
            val book1 = book.find { it.id == record.bookId }
            val user1 = user.find { it.id == record.userId }
            "${book1?.title}(${record.bookId}) borrowed by ${ user1?.name }(${record.userId}) on ${ record.borrowDate }"

        }
    }
}