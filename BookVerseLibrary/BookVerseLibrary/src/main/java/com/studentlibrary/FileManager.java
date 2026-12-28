package com.studentlibrary;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    private static final String DATA_FOLDER = "data";
    private static final String BOOKS_FILE = DATA_FOLDER + File.separator + "books.txt";
    private static final String MEMBERS_FILE = DATA_FOLDER + File.separator + "members.txt";
    private static final String BORROWED_FILE = DATA_FOLDER + File.separator + "borrowed.txt";

    public static void createDataFilesIfNeeded() throws IOException {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        new File(BOOKS_FILE).createNewFile();
        new File(MEMBERS_FILE).createNewFile();
        new File(BORROWED_FILE).createNewFile();
    }

    public static ArrayList<Book> loadBooks() throws IOException {
        createDataFilesIfNeeded();
        ArrayList<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    boolean available = parts[4].equalsIgnoreCase("Available");
                    books.add(new Book(parts[0], parts[1], parts[2], parts[3], available));
                }
            }
        }
        return books;
    }

    public static void saveBooks(ArrayList<Book> books) throws IOException {
        createDataFilesIfNeeded();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                writer.write(book.getId() + "|" + book.getTitle() + "|" + book.getAuthor() + "|" + book.getCategory() + "|" + book.getAvailabilityText());
                writer.newLine();
            }
        }
    }

    public static ArrayList<Student> loadStudents() throws IOException {
        createDataFilesIfNeeded();
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(MEMBERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    students.add(new Student(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        }
        return students;
    }

    public static void saveStudents(ArrayList<Student> students) throws IOException {
        createDataFilesIfNeeded();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBERS_FILE))) {
            for (Student student : students) {
                writer.write(student.getId() + "|" + student.getName() + "|" + student.getEmail() + "|" + student.getLevel());
                writer.newLine();
            }
        }
    }

    public static ArrayList<BorrowRecord> loadBorrowRecords() throws IOException {
        createDataFilesIfNeeded();
        ArrayList<BorrowRecord> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(BORROWED_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    records.add(new BorrowRecord(parts[0], parts[1], parts[2]));
                }
            }
        }
        return records;
    }

    public static void saveBorrowRecords(ArrayList<BorrowRecord> records) throws IOException {
        createDataFilesIfNeeded();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BORROWED_FILE))) {
            for (BorrowRecord record : records) {
                writer.write(record.getBookId() + "|" + record.getStudentId() + "|" + record.getBorrowDate());
                writer.newLine();
            }
        }
    }
}
