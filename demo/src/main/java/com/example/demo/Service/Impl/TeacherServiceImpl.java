package com.example.demo.Service.Impl;

import com.example.demo.Model.Teacher;
import com.example.demo.Service.TeacherService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class TeacherServiceImpl implements TeacherService {
    private Map<String, Teacher> teachers= new HashMap<>();

    @Override
    public Teacher createTeacher(String name,double salary){
        Teacher teacher=new Teacher(name,salary);
        teachers.put(teacher.getTeacherId(),teacher);
        return teacher;
    }
    @Override
    public List<Teacher> getAllTeachers(){
        return new ArrayList<>( teachers.values());
    }
    public Teacher getTeacherById(String id){
        return teachers.get(id);
    }

}
