package com.acc.services;

import com.acc.model.Student;
import com.acc.exceptionhandling.IdNotFoundException;
import com.acc.exceptionhandling.NameNotFoundException;
import com.acc.exceptionhandling.ResourceNotFoundException;
import com.acc.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AttendanceImpl implements AttendanceCalculatable {

    @Override
    public List<Student> getAllStudents() throws ResourceNotFoundException {
        List<Student> allStudents = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getDBConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int totalLectures = rs.getInt("totalLectures");
                int attendedLectures = rs.getInt("attendedLectures");

                Student student = new Student(id, name, totalLectures, attendedLectures);
                allStudents.add(student);
            }

            if (allStudents.isEmpty()) {
                throw new ResourceNotFoundException("No students found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return allStudents;
    }

    @Override
    public Student getStudentById(int id) throws IdNotFoundException {
        String query = "SELECT * FROM students WHERE id = ?";
        try (Connection con = DBConnection.getDBConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                int totalLectures = rs.getInt("totalLectures");
                int attendedLectures = rs.getInt("attendedLectures");

                return new Student(id, name, totalLectures, attendedLectures);
            } else {
                throw new IdNotFoundException("Student with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void addStudent(Student student) {
        String query = "INSERT INTO students (name, totalLectures, attendedLectures) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getDBConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, student.getName());
            pstmt.setInt(2, student.getTotalLectures());
            pstmt.setInt(3, student.getAttendedLectures());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateStudentAttendance(int studentId, int attendedLectures) throws IdNotFoundException {
        String query = "UPDATE students SET attendedLectures = ? WHERE id = ?";

        try (Connection con = DBConnection.getDBConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, attendedLectures);
            pstmt.setInt(2, studentId);

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated == 0) {
                throw new IdNotFoundException("Student with ID " + studentId + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Student> getStudentsWithAttendanceAbove75() throws ResourceNotFoundException {
        List<Student> allStudents = getAllStudents();
        List<Student> filteredStudents = allStudents.stream()
                          .filter(student -> student.getAttendancePercentage() > 75)
                          .collect(Collectors.toList());

        if (filteredStudents.isEmpty()) {
            throw new ResourceNotFoundException("No students found with attendance above 75%");
        }

        return filteredStudents;
    }

    @Override
    public List<Student> getStudentsWithAttendanceBelow75() throws ResourceNotFoundException {
        List<Student> allStudents = getAllStudents();
        List<Student> filteredStudents = allStudents.stream()
                          .filter(student -> student.getAttendancePercentage() <= 75)
                          .collect(Collectors.toList());

        if (filteredStudents.isEmpty()) {
            throw new ResourceNotFoundException("No students found with attendance below 75%");
        }

        return filteredStudents;
    }
}
