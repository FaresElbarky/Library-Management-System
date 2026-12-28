package com.studentlibrary;

public class Student extends Person {
    private String level;

    public Student(String id, String name, String email, String level) {
        super(id, name, email);
        this.level = level;
    }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    @Override
    public String getRole() {
        return "User";
    }
}
