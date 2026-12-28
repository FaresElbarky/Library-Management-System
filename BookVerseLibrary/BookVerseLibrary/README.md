# Student Library Management System

A simple JavaFX OOP project suitable for a student term project.

## Login

Username: `admin`  
Password: `1234`

## How to Run in IntelliJ

1. Open IntelliJ IDEA.
2. Click **Open** and select this project folder.
3. Wait until Maven loads the project.
4. Open the Maven tab: **View > Tool Windows > Maven**.
5. Expand **Plugins > javafx**.
6. Double-click **javafx:run**.

Do not run `MainApp.java` directly using the green run button unless JavaFX VM options are configured.

## Main Features

- Login screen
- Dashboard screen
- Add/view/delete books
- Add/view students
- Borrow book
- Return book
- Report screen
- Text file read/write
- Exception handling
- Simple multithreading when saving report data

## OOP Requirements Covered

- More than five classes
- Inheritance: `Person -> Student/Librarian`, `LibraryItem -> Book/Magazine`
- Polymorphism: methods like `getRole()`, `getItemType()`, `getDetails()`
- Composition: `Library` contains books, students, borrow records, and librarian
- Exception handling: `LibraryException`, `try/catch` for files and validation
- JavaFX GUI with more than five screens

## Project Structure

```text
src/main/java/com/studentlibrary
  MainApp.java
  Library.java
  FileManager.java
  LibraryException.java
  Person.java
  Student.java
  Librarian.java
  LibraryItem.java
  Book.java
  Magazine.java
  BorrowRecord.java

src/main/resources/com/studentlibrary
  style.css

data
  books.txt
  members.txt
  borrowed.txt
```
