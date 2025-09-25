package com.acc.services;

import com.acc.exceptionhandling.IdNotFoundException;
import com.acc.exceptionhandling.ResourceNotFoundException;
import com.acc.model.Student;

import java.util.List;

public interface AttendanceCalculatable {
    List<Student> getAllStudents() throws ResourceNotFoundException;
    Student getStudentById(int id) throws IdNotFoundException;
    void addStudent(Student student);
    void updateStudentAttendance(int studentId, int attendedLectures) throws IdNotFoundException;

    // New methods to fetch students with attendance greater than 75% or less than/equal to 75%
    List<Student> getStudentsWithAttendanceAbove75() throws ResourceNotFoundException;
    List<Student> getStudentsWithAttendanceBelow75() throws ResourceNotFoundException;
}
