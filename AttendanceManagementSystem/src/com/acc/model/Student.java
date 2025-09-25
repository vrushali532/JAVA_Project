package com.acc.model;

public class Student {
    private int id;
    private String name;
    private int totalLectures;
    private int attendedLectures;
    private double attendancePercentage;

    // Constructor
    public Student(int id, String name, int totalLectures, int attendedLectures) {
        this.id = id;
        this.name = name;
        this.totalLectures = totalLectures;
        this.attendedLectures = attendedLectures;
        this.attendancePercentage = calculateAttendancePercentage(); // Calculate on creation
    }

    // Method to calculate attendance percentage
    public double calculateAttendancePercentage() {
        if (totalLectures == 0) {
            return 0.0; // Avoid division by zero
        }
        return (attendedLectures * 100.0) / totalLectures;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalLectures() {
        return totalLectures;
    }

    public void setTotalLectures(int totalLectures) {
        this.totalLectures = totalLectures;
        this.attendancePercentage = calculateAttendancePercentage(); // Recalculate attendance percentage when totalLectures changes
    }

    public int getAttendedLectures() {
        return attendedLectures;
    }

    public void setAttendedLectures(int attendedLectures) {
        this.attendedLectures = attendedLectures;
        this.attendancePercentage = calculateAttendancePercentage(); // Recalculate when attendedLectures changes
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    // Override toString method for better representation
    @Override
    public String toString() {
        return String.format("Student ID: %d, Name: %s, Total Lectures: %d, Attended Lectures: %d, Attendance Percentage: %.2f%%",
                id, name, totalLectures, attendedLectures, attendancePercentage);
    }
}
