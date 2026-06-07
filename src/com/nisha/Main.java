package com.nisha;

import com.nisha.dao.StudentDAO;
import com.nisha.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final StudentDAO dao = new StudentDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            dao.createTable();
            System.out.println("=== Student Grade Management System ===");
            runMenu();
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    private static void runMenu() throws SQLException {
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateMarks();
                case 5 -> deleteStudent();
                case 6 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addStudent() throws SQLException {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Marks (0-100): ");
        double marks = scanner.nextDouble();
        dao.addStudent(new Student(name, email, marks));
    }

    private static void viewAllStudents() throws SQLException {
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) System.out.println("No students found.");
        else dao.printAllStudents(students);
    }

    private static void searchStudent() throws SQLException {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        Student s = dao.getStudentById(id);
        if (s != null) System.out.println(s);
        else System.out.println("Student not found.");
    }

    private static void updateMarks() throws SQLException {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        System.out.print("New Marks: ");
        double marks = scanner.nextDouble();
        dao.updateMarks(id, marks);
    }

    private static void deleteStudent() throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();
        dao.deleteStudent(id);
    }
}
