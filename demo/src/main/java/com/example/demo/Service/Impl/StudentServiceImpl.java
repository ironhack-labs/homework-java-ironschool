package com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class StudentServiceImpl implements StudentService {
    private Map<String, Student> students=new HashMap<>();

    @Override
    public Student createStudent(Student student){
        students.put(student.getStudentId(),student);
        return student;
    }
    @Override
    public Student findById(String id){
        Student student=students.get(id);
        if(student==null){
            throw  new RuntimeException("Student does not exist");
        }
        return student;
    }
    @Override
    public Collection<Student> getAll(){
        return students.values();
    }
    @Override
    public void assignCourse(String studentId, Course course) {
        Student student = findById(studentId);
        student.setCourse(course);
    }

}
