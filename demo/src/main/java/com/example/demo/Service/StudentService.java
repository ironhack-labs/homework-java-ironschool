package com.example.demo.Service;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;

import java.util.Collection;

public interface StudentService {
    Student createStudent(Student student);

    Student findById(String id);

    Collection<Student> getAll();

    void assignCourse(String studentId, Course course);
}
