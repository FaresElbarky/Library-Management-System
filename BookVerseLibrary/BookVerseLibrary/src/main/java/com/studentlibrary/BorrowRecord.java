package com.studentlibrary;

public class BorrowRecord {
    private String bookId;
    private String studentId;
    private String borrowDate;

    public BorrowRecord(String bookId, String studentId, String borrowDate) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.borrowDate = borrowDate;
    }

    public String getBookId() { return bookId; }
    public String getStudentId() { return studentId; }
    public String getBorrowDate() { return borrowDate; }
}
