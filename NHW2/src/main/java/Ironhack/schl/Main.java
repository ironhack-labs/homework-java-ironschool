package Ironhack.schl;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the name of the school
        System.out.print("Enter the name of the school: ");
        String schoolName = scanner.nextLine();

        // Prompt the user for the number of teachers, courses, and students
        System.out.print("Enter the number of teachers: ");
        int numTeachers = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter the number of courses: ");
        int numCourses = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine();

        // Create ArrayLists to store teachers, courses, and students
        ArrayList<Teacher> teachers = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Student> students = new ArrayList<>();

        // Collect and store teacher details
        for (int i = 0; i < numTeachers; i++) {
            System.out.println("Enter teacher details for Teacher " + (i + 1));
            System.out.print("Name: ");
            String teacherName = scanner.nextLine();
            System.out.print("Email: ");
            String teacherEmail = scanner.nextLine();

            Teacher teacher = new Teacher(teacherName, teacherEmail);
            teachers.add(teacher);
        }

        // Collect and store course details
        for (int i = 0; i < numCourses; i++) {
            System.out.println("Enter course details for Course " + (i + 1));
            System.out.print("Name: ");
            String courseName = scanner.nextLine();

            Course course = new Course(courseName);
            courses.add(course);
        }

        // Collect and store student details
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Enter student details for Student " + (i + 1));
            System.out.print("Name: ");
            String studentName = scanner.nextLine();
            System.out.print("Address: ");
            String studentAddress = scanner.nextLine();
            System.out.print("Email: ");
            String studentEmail = scanner.nextLine();

            Student student = new Student(studentName, studentAddress, studentEmail);
            students.add(student);
        }

        // Close the scanner
        scanner.close();

        // You can now use the ArrayLists to store and manipulate the data
    }
}