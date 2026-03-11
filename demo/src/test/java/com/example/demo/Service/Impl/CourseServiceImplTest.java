package com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Teacher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseServiceImplTest {

    CourseServiceImpl courseService = new CourseServiceImpl();

    @Test
    void createCourse() {
        Course course = new Course("Spring Boot", 700);

        Course created = courseService.createCourse(course);

        assertNotNull(created);
        assertEquals("Spring Boot", created.getName());
    }

    @Test
    void findById() {
        Course course = new Course("Java", 500);
        courseService.createCourse(course);

        Course found = courseService.findById(course.getCourseId());

        assertNotNull(found);
        assertEquals(course.getCourseId(), found.getCourseId());
    }

    @Test
    void getAllCourses() {
        courseService.createCourse(new Course("Java", 500));
        courseService.createCourse(new Course("Python", 600));

        assertEquals(2, courseService.getAllCourses().size());
    }

    @Test
    void assignTeacher() {
        Course course = new Course("Spring", 800);
        courseService.createCourse(course);

        Teacher teacher = new Teacher("John", 4000);

        courseService.assignTeacher(course.getCourseId(), teacher);

        assertEquals(teacher, course.getTeacher());
    }
}