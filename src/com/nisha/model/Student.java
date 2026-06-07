package com.nisha.model;

public class Student {

    private int id;
    private String name;
    private String email;
    private double marks;
    private String grade;

    public Student() {}

    public Student(int id, String name, String email, double marks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    public Student(String name, String email, double marks) {
        this.name = name;
        this.email = email;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else return "F";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-25s | %-6.1f | %-5s |",
                id, name, email, marks, grade);
    }
}
