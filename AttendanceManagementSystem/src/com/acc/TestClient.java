package com.acc;

import com.acc.exceptionhandling.ResourceNotFoundException;
import com.acc.exceptionhandling.IdNotFoundException;
import com.acc.exceptionhandling.NameNotFoundException;
import com.acc.model.Student;
import com.acc.services.AttendanceImpl;

import java.util.List;
import java.util.Scanner;

public class TestClient {

    public static void main(String[] args) throws NameNotFoundException {
        Scanner scanner = new Scanner(System.in);
        AttendanceImpl attendanceService = new AttendanceImpl();

        while (true) {
            System.out.println();           
            System.out.println("Welcome to the Student Attendance Management System");
            System.out.println();
            System.out.println("1. View all students with attendance > 75%");
            System.out.println("2. View all students with attendance <= 75%");
            System.out.println("3. View all student records");
            System.out.println("4. Add new student");
            System.out.println("5. Update student attendance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        // View all students with attendance > 75%
                        List<Student> studentsAbove75 = attendanceService.getStudentsWithAttendanceAbove75();
                        if (studentsAbove75.isEmpty()) {
                            System.out.println("No students found with attendance greater than 75%");
                        } else {
                            System.out.println("Students with attendance > 75%:");
                            printStudentTable(studentsAbove75);
                        }
                        break;
                    case 2:
                        // View all students with attendance <= 75%
                        List<Student> studentsBelow75 = attendanceService.getStudentsWithAttendanceBelow75();
                        if (studentsBelow75.isEmpty()) {
                            System.out.println("No students found with attendance less than or equal to 75%");
                        } else {
                            System.out.println("Students with attendance <= 75%:");
                            printStudentTable(studentsBelow75);
                        }
                        break;
                    case 3:
                        // View all student records
                        List<Student> allStudents = attendanceService.getAllStudents();
                        if (allStudents.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            System.out.println("All student records:");
                            printStudentTable(allStudents);
                        }
                        break;
                    case 4:
                        // Add new student
                        System.out.print("Enter Student Name: ");
                        String name = scanner.next();
                        System.out.print("Enter Total Lectures: ");
                        int totalLectures = scanner.nextInt();
                        System.out.print("Enter Attended Lectures: ");
                        int attendedLectures = scanner.nextInt();

                        Student newStudent = new Student(0, name, totalLectures, attendedLectures);
                        attendanceService.addStudent(newStudent);
                        System.out.println("Student added successfully!");
                        break;
                    case 5:
                        // Update student attendance
                        System.out.print("Enter Student ID to Update: ");
                        int studentId = scanner.nextInt();
                        System.out.print("Enter new attended lectures: ");
                        int updatedAttendedLectures = scanner.nextInt();
                        attendanceService.updateStudentAttendance(studentId, updatedAttendedLectures);
                        System.out.println("Student attendance updated!");
                        break;
                    case 6:
                        // Exit
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (ResourceNotFoundException | IdNotFoundException e) {
                System.out.println("Sorry: " + e.getMessage());
            }
        }
    }

    // Method to print student records in a table-like format
    private static void printStudentTable(List<Student> students) {
        // Print header
        System.out.printf("%-10s %-20s %-15s %-15s %-20s\n", "ID", "     Name      ", "Total Lectures  ", "Attended Lectures  ", "Attendance Percentage");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");

        // Print student data
        for (Student student : students) {
            System.out.printf("%-10d %-20s %-15d %-15d %-20.2f\n", student.getId(), student.getName(), student.getTotalLectures(), student.getAttendedLectures(), student.getAttendancePercentage());
            System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        }
    }
}
