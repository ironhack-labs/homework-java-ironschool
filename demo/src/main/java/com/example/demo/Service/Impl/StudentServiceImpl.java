package com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.StudentService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentServiceImpl implements StudentService {
    private Map<String, Student> students=new HashMap<>();
    private final CourseService courseService;

    public StudentServiceImpl(CourseService courseService){
        this.courseService = courseService;
    }

    @Override
    public Student createStudent(String name,String address,String email){
        Student student=new Student(name,address,email);
        students.put(student.getStudentId(),student);
        return student;
    }

    @Override
    public Student getStudentById(String id){
        Student student=students.get(id);
        if(student==null){
            throw  new RuntimeException("Student does not exist");
        }
        return student;
    }

    @Override
    public void updateStudent(String studentId,String newName,String newAddress,String newEmail){
        Student student=getStudentById(studentId);
        student.setName(newName);
        student.setAddress(newAddress);
        student.setEmail(newEmail);
    }

    @Override
    public void deleteStudent(String studentId){
        students.remove(studentId);
    }

    @Override
    public void enrollStudentInCourse(String studentId,String courseId){
        Student student=getStudentById(studentId);
        Course course= courseService.findById(courseId);
        course.setCourseId(courseId);
        student.setCourse(course);
    }

    @Override
    public void unenrollStudentFromCourse(String studentId){
        Student student=getStudentById(studentId);
        student.setCourse(null);
    }

    @Override
    public List<Student> getEnrolledStudents(String courseId){
        List<Student> studentEnrolled=new ArrayList<>();
        for(Student student:students.values()){
            if(student.getCourse()!=null && student.getCourse().getCourseId().equals(courseId)){
                studentEnrolled.add(student);
            }
        }
        return studentEnrolled;
    }

    @Override
    public Course getCourseForStudent(String studentId){
        Student student=getStudentById(studentId);
        return student.getCourse();
    }

}