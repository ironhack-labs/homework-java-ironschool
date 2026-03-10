package com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Teacher;
import com.example.demo.Service.CourseService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CourseServiceImpl implements CourseService {
    private Map<String , Course> courses=new HashMap<>();

    @Override
    public Course createCourse(Course course){
        courses.put(course.getCourseId(),course);
        return course;
    }
    @Override
    public Course findById(String id){
        Course course=courses.get(id);
        if(course==null){
            throw new RuntimeException("Course cannot be null");
        }
        return course;
    }
    @Override
    public Collection<Course> getAllCourses(){
        return courses.values();
    }
    @Override
    public void assignTeacher(String courseId, Teacher teacher){
        Course course=findById(courseId);
        course.setTeacher(teacher);
    }
}
