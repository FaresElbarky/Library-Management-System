package com.studentlibrary;

public class Book extends LibraryItem {
    private String author;
    private String Type;

    public Book(String id, String title, String author, String Type, boolean Borrowed) {
        super(id, title, Borrowed);
        this.author = author;
        this.Type = Type;
    }

    public String getAuthor() { return author; }
    public String getCategory() { return Type; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.Type = category; }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public String getDetails() {
        return author + " - " + Type;
    }
}
