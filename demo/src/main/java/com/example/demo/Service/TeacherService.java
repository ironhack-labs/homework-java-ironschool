package com.example.demo.Service;

import com.example.demo.Model.Teacher;

import java.util.Collection;
import java.util.List;

public interface TeacherService {
    Teacher createTeacher(String name,double salary);
    List<Teacher> getAllTeachers();
    Teacher getTeacherById(String id);
}
