wpackage com.example.demo.Service.Impl;

import com.example.demo.Model.Course;
import com.example.demo.Model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceImplTest {

    StudentServiceImpl studentService;
    CourseServiceImpl courseService;

    @BeforeEach
    void setUp() {
        courseService = new CourseServiceImpl();
        studentService = new StudentServiceImpl(courseService);
    }

    @Test
    void createStudent() {
        Student created = studentService.createStudent("John", "Street 1", "john@test.com");

        assertNotNull(created);
        assertEquals("John", created.getName());
    }

    @Test
    void getStudentById() {
        Student student = studentService.createStudent("Anna", "Street 2", "anna@test.com");

        Student found = studentService.getStudentById(student.getStudentId());

        assertEquals(student.getStudentId(), found.getStudentId());
    }

    @Test
    void enrollStudentInCourse() {
        Student student = studentService.createStudent("Mark", "Addr", "mark@mail.com");

        Course course = new Course("Java", 500);

        studentService.enrollStudentInCourse(student.getStudentId(), course.getCourseId());

        assertNotNull(student.getCourse());
    }

    @Test
    void unenrollStudentFromCourse() {
        Student student = studentService.createStudent("Tom", "Addr", "tom@mail.com");

        Course course = new Course("Java", 500);
        studentService.enrollStudentInCourse(student.getStudentId(), course.getCourseId());

        studentService.unenrollStudentFromCourse(student.getStudentId());

        assertNull(student.getCourse());
    }

    @Test
    void getEnrolledStudents() {
        Student s1 = studentService.createStudent("A", "Addr", "a@mail.com");
        Student s2 = studentService.createStudent("B", "Addr", "b@mail.com");

        Course course = new Course("Spring", 600);

        studentService.enrollStudentInCourse(s1.getStudentId(), course.getCourseId());
        studentService.enrollStudentInCourse(s2.getStudentId(), course.getCourseId());

        assertEquals(2, studentService.getEnrolledStudents(course.getCourseId()).size());
    }
}D