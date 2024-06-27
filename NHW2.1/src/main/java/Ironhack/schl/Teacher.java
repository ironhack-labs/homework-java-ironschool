package Ironhack.schl;

public class Teacher {
    private String teacherId;
    private String name;
    private double salary;

    //Constructor
    public Teacher(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    //Getter Methods
    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getName() {
        return name;
    }
    //Setter Methods
    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "teacherId='" + teacherId + '\'' +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
