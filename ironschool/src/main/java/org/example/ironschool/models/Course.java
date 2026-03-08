package org.example.ironschool.models;

public class Course {

    private static int counter = 1;

    private String courseId;
    private String name;
    private double price;
    private double money_earned;
    private Teacher teacher;

    public Course(String name, double price) {
        this.courseId = "C" + counter++;
        this.name = name;
        this.price = price;
        this.money_earned = 0;
        this.teacher = null;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getMoney_earned() {
        return money_earned;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public void addMoneyEarned(double amount) {
        this.money_earned += amount;
    }
}