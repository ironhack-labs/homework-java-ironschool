package com.example.demo.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Course {
    private String courseId;
    private String name;
    private double price;
    private double money_earned;
    private Teacher teacher;
    List<Student> students=new ArrayList<Student>();

    public Course(String name,double price){
        this.courseId= UUID.randomUUID().toString();
        this.name=name;
        this.price=price;
        this.money_earned=0.0;
        this.teacher=null;
    }

    public String getCourseId(){
        return courseId;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public double getMoney_earned(){
        return money_earned;
    }
    public Teacher getTeacher(){
        return  teacher;
    }
    public void setCourseId(String courseId){
        this.courseId=courseId;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setMoney_earned(double money_earned){
        this.money_earned=money_earned;
    }
    public void setTeacher(Teacher teacher){
        this.teacher=teacher;
    }
    public void enrollStudent(Student student) {
        students.add(student);
        money_earned += price;
    }
}
