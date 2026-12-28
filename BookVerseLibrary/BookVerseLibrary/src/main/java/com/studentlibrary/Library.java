package com.studentlibrary;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Student> students;
    private ArrayList<BorrowRecord> borrowRecords;
    private Librarian librarian;

    public Library() {
        librarian = new Librarian("L001", "Library Admin", "admin@library.com");
        books = new ArrayList<>();
        students = new ArrayList<>();
        borrowRecords = new ArrayList<>();
    }

    public void loadData() throws IOException {
        books = FileManager.loadBooks();
        students = FileManager.loadStudents();
        borrowRecords = FileManager.loadBorrowRecords();
    }

    public void saveData() throws IOException {
        FileManager.saveBooks(books);
        FileManager.saveStudents(students);
        FileManager.saveBorrowRecords(borrowRecords);
    }

    public ArrayList<Book> getBooks() { return books; }
    public ArrayList<Student> getStudents() { return students; }
    public ArrayList<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public Librarian getLibrarian() { return librarian; }

    public void addBook(Book book) throws LibraryException {
        if (findBookById(book.getId()) != null) {
            throw new LibraryException("Book ID already exists.");
        }
        books.add(book);
    }

    public void deleteBook(String bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (book == null) throw new LibraryException("Book not found.");
        if (!book.isAvailable()) throw new LibraryException("Cannot delete a borrowed book.");
        books.remove(book);
    }

    public void addStudent(Student student) throws LibraryException {
        if (findStudentById(student.getId()) != null) {
            throw new LibraryException("Student ID already exists.");
        }
        students.add(student);
    }

    public void borrowBook(String bookId, String studentId) throws LibraryException {
        Book book = findBookById(bookId);
        Student student = findStudentById(studentId);
        if (book == null) throw new LibraryException("Book not found.");
        if (student == null) throw new LibraryException("Student not found.");
        if (!book.isAvailable()) throw new LibraryException("This book is already borrowed.");
        book.setAvailable(false);
        borrowRecords.add(new BorrowRecord(bookId, studentId, LocalDate.now().toString()));
    }

    public void returnBook(String bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (book == null) throw new LibraryException("Book not found.");
        if (book.isAvailable()) throw new LibraryException("This book is not borrowed.");
        book.setAvailable(true);
        borrowRecords.removeIf(record -> record.getBookId().equalsIgnoreCase(bookId));
    }

    public Book findBookById(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) return book;
        }
        return null;
    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) return student;
        }
        return null;
    }

    public int getAvailableBooksCount() {
        int count = 0;
        for (Book book : books) {
            if (book.isAvailable()) count++;
        }
        return count;
    }

    public int getBorrowedBooksCount() {
        return books.size() - getAvailableBooksCount();
    }
}
