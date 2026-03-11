package com.example.demo.Service.Impl;

import com.example.demo.Model.Teacher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeacherServiceImplTest {

    TeacherServiceImpl teacherService = new TeacherServiceImpl();

    @Test
    void createTeacher() {
        Teacher teacher = teacherService.createTeacher("John", 5000);

        assertNotNull(teacher);
        assertEquals("John", teacher.getName());
    }

    @Test
    void getAllTeachers() {
        teacherService.createTeacher("John", 5000);
        teacherService.createTeacher("Anna", 6000);

        assertEquals(2, teacherService.getAllTeachers().size());
    }

    @Test
    void getTeacherById() {
        Teacher teacher = teacherService.createTeacher("Mark", 4500);

        Teacher found = teacherService.getTeacherById(teacher.getTeacherId());

        assertEquals(teacher.getTeacherId(), found.getTeacherId());
    }
}