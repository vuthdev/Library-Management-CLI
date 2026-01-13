import model.Book
import model.BorrowResult
import model.Category
import model.ReturnResult
import model.User
import service.LibraryService

fun main() {
    val libraryService = LibraryService()
    val allCustomer = listOf(
        User(1, "Win"),
        User(2, "Vuth"),
    )

    val books = listOf(
        Book(1, "The Stranger", "Albert Camus", Category.PHILOSOPHICAL),
        Book(2, "Mindset", "Albert Camus", Category.PHILOSOPHICAL),
        Book(3, "The Morning", "Sereyvuth Duong", Category.HISTORY),
    )

    allCustomer.forEach { libraryService.addUser(it) }
    books.forEach { libraryService.addBook(it) }

    println(libraryService.listAllBorrowBooks())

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
                    val userId = (libraryService.getAllUsers().maxOf { it.id }) + 1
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
                    val bookId = (libraryService.getAllBooks().maxOf { it.id } ?: 0) + 1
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
                        4 -> Category.PHILOSOPHICAL
                        5 -> Category.TECHNOLOGY
                        else -> null
                    }

                    if (category != null) {
                        libraryService.addBook(Book(bookId, title, author, category))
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
            5 -> println(libraryService.listAllUsers())
            6 -> println(libraryService.listAllBooks())
            7 -> println(libraryService.listAllAvailableBooks())
            8 -> println(libraryService.listAllBorrowBooks())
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
