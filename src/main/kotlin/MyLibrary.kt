import kotlinx.serialization.json.Json
import model.Book
import model.BorrowResult
import model.Category
import model.ReturnResult
import model.User
import service.LibraryService
import java.io.File
import kotlin.js.ExperimentalJsFileName

fun main() {
    val libraryService = LibraryService()
//    val allCustomer = listOf(
//        User(1, "Win"),
//        User(2, "Vuth"),
//    )
//
//    val books = listOf(
//        Book(1, "The Stranger", "Albert Camus", Category.PHILOSOPHICAL),
//        Book(2, "Mindset", "Albert Camus", Category.PHILOSOPHICAL),
//        Book(3, "The Morning", "Sereyvuth Duong", Category.HISTORY),
//    )



    fun loadBooksFromFile(fileName: String): List<Book> {
        val jsonString = File(fileName).readText()
        return Json.decodeFromString(jsonString)
    }

    while(true) {
        println("------------Library----------")
        println("1. add user")
        println("2. add book")
        println("3. borrow a book")
        println("4. return a book")
        println("5. list all users")
        println("6. list all books")
        println("7. list available books")
        println("8. list all borrowed books")
        println("9. Exit")
        print("Choose the menu: ")
        val choose: Int = readln().toInt()
        when (choose) {
            1 -> {
                while(true) {
                    val userId = (libraryService.getAllUsers().maxOfOrNull { it.id } ?: 0) + 1
                    print("Enter a user name: ")
                    val userName = readln()
                    libraryService.addUser(User(userId, userName))

                    println("User added successfully")
                    print("Do you want to add another user? (y/n): ")
                    val again = readln().lowercase()
                    if (again != "yes" && again != "y") {
                        break
                    }
                }

            }

            2 -> {
                while(true) {
                    val bookId = (libraryService.getAllBooks().maxOfOrNull { it.id } ?: 0) + 1
                    print("Enter book title: ")
                    val title: String = readlnOrNull().toString()
                    print("Enter book author: ")
                    val author: String = readlnOrNull().toString()
                    println("All Category lists")
                    println("1. FICTION")
                    println("2. SCIENCE")
                    println("3. HISTORY")
                    println("4. TECHNOLOGY")
                    println("5. PHILOSOPHICAL")
                    print("Enter book category number: ")
                    val categoryNumber: Int = readln().toInt()
                    val category: Category? = when (categoryNumber) {
                        1 -> Category.FICTION
                        2 -> Category.SCIENCE
                        3 -> Category.HISTORY
                        4 -> Category.TECHNOLOGY
                        5 -> Category.PHILOSOPHICAL
                        else -> null
                    }

                    if (category != null) {
                        libraryService.addBook(Book(bookId, title, author, category, true))
                    } else {
                        print("Wrong category number")
                    }

                    println("Book added successfully")
                    print("Do you want to add another book? (y/n): ")
                    val again = readln().lowercase()
                    if (again != "yes" && again != "y") {
                        break
                    }
                }
            }
            3 -> {
                print("Enter a user id: ")
                val userId = readln().toInt()
                print("Enter a book id: ")
                val bookId = readln().toInt()

                when (val result = libraryService.borrowBook(bookId, userId)) {
                    is BorrowResult.Success -> println("Successfully borrowed!")
                    is BorrowResult.Error -> println(result.message)
                }
            }
            4 -> {
                print("Enter a user id: ")
                val userId = readln().toInt()
                print("Enter a book id: ")
                val bookId = readln().toInt()

                when (val result = libraryService.returnBook(bookId, userId)) {
                    is ReturnResult.Success -> println("Successfully returned!")
                    is ReturnResult.Error -> println(result.message)
                }
            }
            5 -> {
                println("==================[ List Users ]=================")
                println(libraryService.listAllUsers())
                println("=================================================")
            }
            6 -> {
                println("==================[ List Books ]=================")
                println(libraryService.listAllBooks())
                println("=================================================")
            }
            7 -> {
                println("==================[ List Available Books ]=================")
                println(libraryService.listAllAvailableBooks())
                println("===========================================================")
            }
            8 -> {
                println("==================[ List Borrowed Books ]=================")
                println(libraryService.listAllBorrowBooks())
                println("==========================================================")
            }
            9 -> {
                println("Exiting program...")
                break
            }
            else -> {
                println("Wrong number please enter between 1 - 6")
                continue
            }
        }
    }
}
