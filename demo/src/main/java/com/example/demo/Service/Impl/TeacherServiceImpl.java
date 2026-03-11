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

    @Override
    public void updateTeacher(String id,String newName,double newSalary){
        Teacher teacher=teachers.get(id);
        if(teacher!=null){
            teacher.setName(newName);
            teacher.setSalary(newSalary);
        }
    }

    @Override
    public Teacher getTeacherById(String id){
        if (id == null) {
            throw new IllegalArgumentException("Id can't be null!");
        }
        return teachers.get(id);
    }

    @Override
    public void deleteTeacher(String id){
        teachers.remove(id);
    }

}
