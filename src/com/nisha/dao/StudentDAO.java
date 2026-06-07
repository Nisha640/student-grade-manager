package com.nisha.dao;

import com.nisha.model.Student;
import com.nisha.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void createTable() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS students (
                    id    INT AUTO_INCREMENT PRIMARY KEY,
                    name  VARCHAR(100) NOT NULL,
                    email VARCHAR(150) UNIQUE NOT NULL,
                    marks DOUBLE NOT NULL,
                    grade VARCHAR(3) NOT NULL
                )
                """;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, email, marks, grade) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setDouble(3, student.getMarks());
            ps.setString(4, student.getGrade());
            ps.executeUpdate();
            System.out.println("Student added: " + student.getName());
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY marks DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("marks")
                ));
            }
        }
        return students;
    }

    public Student getStudentById(int id) throws SQLException {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("marks")
                );
            }
        }
        return null;
    }

    public void updateMarks(int id, double newMarks) throws SQLException {
        String sql = "UPDATE students SET marks = ?, grade = ? WHERE id = ?";
        Student temp = new Student("", "", newMarks);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newMarks);
            ps.setString(2, temp.getGrade());
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Marks updated." : "Student not found.");
        }
    }

    public void deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted." : "Student not found.");
        }
    }

    public void printAllStudents(List<Student> students) {
        System.out.println("\n" + "=".repeat(75));
        System.out.printf("| %-4s | %-20s | %-25s | %-6s | %-5s |%n",
                "ID", "Name", "Email", "Marks", "Grade");
        System.out.println("=".repeat(75));
        students.forEach(System.out::println);
        System.out.println("=".repeat(75));
        System.out.println("Total students: " + students.size());
    }
}
