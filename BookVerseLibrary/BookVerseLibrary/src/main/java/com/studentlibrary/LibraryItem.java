package com.studentlibrary;

public abstract class LibraryItem {
    protected String id;
    protected String title;
    protected boolean Borrowed;

    public LibraryItem(String id, String title, boolean Borrowed) {
        this.id = id;
        this.title = title;
        this.Borrowed   = Borrowed;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return Borrowed; }
    public String getAvailabilityText() { return Borrowed ? "Available" : "Borrowed"; }

    public void setTitle(String title) { this.title = title; }
    public void setAvailable(boolean available) { this.Borrowed = available; }

    public abstract String getItemType();
    public abstract String getDetails();
}
