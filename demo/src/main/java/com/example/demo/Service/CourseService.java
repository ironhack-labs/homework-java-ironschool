package com.example.demo.Service;

import com.example.demo.Model.Course;
import com.example.demo.Model.Teacher;

import java.util.Collection;


public interface CourseService {
    Course createCourse(Course course);

    Course findById(String id);

    Collection<Course> getAllCourses();
    void assignTeacher(String courseId, Teacher teacher);
}
