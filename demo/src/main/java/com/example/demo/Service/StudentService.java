package com.example.demo.Service;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;

import java.util.List;

public interface StudentService {

    Student createStudent(String name, String address, String email);

    Student getStudentById(String studentId);

    void updateStudent(String studentId, String newName, String newAddress, String newEmail);

    void deleteStudent(String studentId);

    void enrollStudentInCourse(String studentId, String courseId);

    void unenrollStudentFromCourse(String studentId);

    List<Student> getEnrolledStudents(String courseId);

    Course getCourseForStudent(String studentId);

}