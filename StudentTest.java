package testingProject;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;

public class StudentTest {

    @Test
    public void testStudentConstructor() {
        Student s = new Student(null, null);
        assertEquals("0000", s.getId());
        assertEquals("Unknown", s.getName());
        assertNotNull(s.getCourses());
    }
    
    @Test
    public void testValidConstructor() {
        Student s = new Student("123", "John");
        assertEquals("123", s.getId());
        assertEquals("John", s.getName());
    }

    @Test
    public void testEnrollCourse() {
        Student s = new Student("1", "Test");
        Course c = new Course("Math", 3, "A");
        s.enrollCourse(c);
        s.enrollCourse(null); // Should be ignored
        
        List<Course> list = s.getCourses();
        assertEquals(1, list.size());
        assertEquals("Math", list.get(0).getCourseName());
    }

    @Test
    public void testCalculateGPAEmpty() {
        Student s = new Student("1", "Test");
        assertEquals(0.0, s.calculateGPA(), 0.01);
    }

    @Test
    public void testCalculateGPANormal() {
        Student s = new Student("1", "Test");
        // A (4.0 * 3) + B (3.0 * 3) = 12 + 9 = 21 points. 
        // 6 credits. GPA = 21 / 6 = 3.5
        s.enrollCourse(new Course("Math", 3, "A")); 
        s.enrollCourse(new Course("Phys", 3, "B"));
        assertEquals(3.5, s.calculateGPA(), 0.01);
    }
}