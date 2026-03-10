package com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceImplTest {
    StudentServiceImpl studentService = new StudentServiceImpl();

    @Test
    void createStudent() {
        Student student = new Student("John", "Street 1", "john@test.com");

        Student created = studentService.createStudent(student);

        assertNotNull(created);
        assertEquals("John", created.getName());
    }

    @Test
    void findById() {
        Student student = new Student("Anna", "Street 2", "anna@test.com");
        studentService.createStudent(student);

        Student found = studentService.findById(student.getStudentId());

        assertEquals(student.getStudentId(), found.getStudentId());
    }

    @Test
    void getAllStudents() {
        studentService.createStudent(new Student("A", "Addr", "a@mail.com"));
        studentService.createStudent(new Student("B", "Addr", "b@mail.com"));

        assertEquals(2, studentService.getAll().size());
    }

    @Test
    void assignCourse() {
        Student student = new Student("Mark", "Addr", "mark@mail.com");
        studentService.createStudent(student);

        Course course = new Course("Java", 500);

        studentService.assignCourse(student.getStudentId(), course);

        assertEquals(course, student.getCourse());
    }
}