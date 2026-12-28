# Library Management System Report

## 1. Problem Statement

The Library Management System is a simple desktop application created using JavaFX. The system helps a librarian manage books, students, borrowing, and returning books. The main goal is to reduce manual paper work and provide a simple graphical interface for common library operations.

## 2. Project Objectives

- Allow the librarian to login.
- Add, view, and delete books.
- Add and view student members.
- Borrow available books.
- Return borrowed books.
- Display simple reports about books and borrowing.
- Save and load data using text files.

## 3. Screens Included

1. Login Screen
2. Dashboard Screen
3. Books Screen
4. Students Screen
5. Borrow Book Screen
6. Return Book Screen
7. Reports Screen

## 4. OOP Concepts Used

### Classes

The project contains more than five classes:

- MainApp
- Library
- FileManager
- Person
- Student
- Librarian
- LibraryItem
- Book
- Magazine
- BorrowRecord
- LibraryException

### Inheritance

Inheritance is used in two parts:

```text
Person
 ├── Student
 └── Librarian
```

```text
LibraryItem
 ├── Book
 └── Magazine
```

### Polymorphism

Polymorphism is used through overridden methods:

- `getRole()` in Student and Librarian
- `getItemType()` in Book and Magazine
- `getDetails()` in Book and Magazine

### Composition

The `Library` class contains:

- A list of books
- A list of students
- A list of borrow records
- A librarian object

This means the library is composed of these objects.

### Exception Handling

The project uses exception handling to manage:

- Empty required fields
- Duplicate book IDs
- Duplicate student IDs
- Borrowing unavailable books
- Returning books that are not borrowed
- File read/write errors

A custom exception class named `LibraryException` is used.

## 5. File Storage

The system reads and writes data from text files:

- `data/books.txt`
- `data/members.txt`
- `data/borrowed.txt`

Example book format:

```text
B001|Clean Code|Robert Martin|Programming|Available
```

## 6. Bonus Points

The project includes:

- Reading and writing data from text files
- Attractive GUI using CSS
- Simple multithreading in the report screen save button
- OOP design outside very basic procedural code

## 7. Class Diagram

```text
                 +----------------+
                 |     Person     |
                 +----------------+
                 | id             |
                 | name           |
                 | email          |
                 +----------------+
                 | getRole()      |
                 +-------+--------+
                         |
        +----------------+----------------+
        |                                 |
+---------------+                 +---------------+
|    Student    |                 |   Librarian   |
+---------------+                 +---------------+
| level         |                 |               |
+---------------+                 +---------------+


              +-------------------+
              |    LibraryItem    |
              +-------------------+
              | id                |
              | title             |
              | available         |
              +-------------------+
              | getItemType()     |
              | getDetails()      |
              +---------+---------+
                        |
        +---------------+---------------+
        |                               |
+---------------+               +---------------+
|     Book      |               |   Magazine    |
+---------------+               +---------------+
| author        |               | issueNumber   |
| category      |               +---------------+
+---------------+


+------------------------------------------------+
|                    Library                     |
+------------------------------------------------+
| ArrayList<Book> books                          |
| ArrayList<Student> students                    |
| ArrayList<BorrowRecord> borrowRecords          |
| Librarian librarian                            |
+------------------------------------------------+
| addBook()                                      |
| addStudent()                                   |
| borrowBook()                                   |
| returnBook()                                   |
| saveData()                                     |
| loadData()                                     |
+------------------------------------------------+
```

## 8. Conclusion

This project satisfies the required OOP concepts and JavaFX GUI requirements. It is designed to be simple, understandable, and suitable for a student discussion.
