---

## 📚 Library Management System CLI (Kotlin)

This project is a **Command Line Library Management System** built using **Kotlin**.
It allows librarians or users to manage books, users, and borrowing records directly from the terminal with persistent storage using JSON files.

The system supports adding users and books, borrowing and returning books, and viewing library records in a simple interactive menu-based CLI.

---

## 🚀 Features

* Add library users
* Add books with categories
* Borrow books
* Return borrowed books
* Limit users to a maximum of **3 borrowed books**
* Track borrow and return dates
* View:

  * All users
  * All books
  * Available books
  * Borrowed books
* Persistent data storage using JSON files

---

## 📌 Menu Options

```text
1. Add user
2. Add book
3. Borrow a book
4. Return a book
5. List all users
6. List all books
7. List available books
8. List borrowed books
9. Exit
```

---

## 📂 Data Storage

All data is stored locally using JSON files:

* `users.json` — stores user information
* `books.json` — stores book details
* `borrows.json` — stores borrow records

This ensures data is saved even after the program exits.

---

## 🛠 Tech Stack

* **Kotlin**
* **Kotlinx Serialization**
* **JSON file-based storage**
* **Java Time API (LocalDate)**

---

## 📖 Book Categories

* FICTION
* SCIENCE
* HISTORY
* TECHNOLOGY
* PHILOSOPHICAL

---
