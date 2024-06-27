package Ironhack.schl;

public class Course {
    private String courseID;
    private String name;
    private double price;
    private double moneyEarned;
    private Teacher teacher;

    // New constructor to add
    public Course(String courseID, String name, double price) {
        this.courseID = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.moneyEarned = 0; // Initialize moneyEarned to 0
    }

    // Getter methods
    public Course(String name, double price) {
        this.price = price;
        this.name = name;
    }

    public String getCourseID() {
        return courseID;
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    // Setter methods
    public void setPrice(double price) {
        this.price = price;
    }

    public double getMoneyEarned() {
        return moneyEarned;
    }

    public void setMoneyEarned(double moneyEarned) {
        this.moneyEarned = moneyEarned;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseID='" + courseID + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", moneyEarned=" + moneyEarned +
                ", teacher=" + teacher +
                '}';
    }
}
