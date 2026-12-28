package com.studentlibrary;

public class Magazine extends LibraryItem {
    private int PrintNumber;

    public Magazine(String id, String title, int issueNumber, boolean available) {
        super(id, title, available);
        this.PrintNumber = issueNumber;
    }

    public int getIssueNumber() { return PrintNumber; }
    public void setIssueNumber(int issueNumber) { this.PrintNumber = PrintNumber; }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    @Override
    public String getDetails() {
        return "Print:  " + PrintNumber;
    }
}
