package com.example.demo.Controller;

import com.example.demo.Model.Course;
import com.example.demo.Model.Teacher;
import com.example.demo.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<Collection<Course>> getAllCourses(){
        Collection<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course){
        Course created = courseService.createCourse(course);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<Course> getCourseById(@PathVariable String courseId){
        Course course = courseService.findById(courseId);
        return ResponseEntity.ok(course);
    }

    @PostMapping("/{courseId}/teacher")
    public ResponseEntity<Void> assignTeacher(@PathVariable String courseId,
                                              @RequestBody Teacher teacher){
        courseService.assignTeacher(courseId, teacher);
        return ResponseEntity.ok().build();
    }
}