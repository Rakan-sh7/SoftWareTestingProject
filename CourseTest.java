package testingProject;

import static org.junit.Assert.*;
import org.junit.Test;

public class CourseTest {

    @Test
    public void testValidCourse() {
        Course c = new Course("Java", 3, "A");
        assertEquals("Java", c.getCourseName());
        assertEquals(3, c.getCreditHours());
        assertEquals("A", c.getLetterGrade());
        assertEquals(4.0, c.getGradePoint(), 0.01);
    }

    @Test
    public void testInvalidName() {
        Course c = new Course("", 3, "A");
        assertEquals("Unknown", c.getCourseName());
        
        Course c2 = new Course(null, 3, "A");
        assertEquals("Unknown", c2.getCourseName());
    }

    @Test
    public void testInvalidCredits() {
        Course cLow = new Course("Java", 0, "A");
        assertEquals(3, cLow.getCreditHours()); // Default is 3
        
        Course cHigh = new Course("Java", 7, "A");
        assertEquals(3, cHigh.getCreditHours());
    }

    @Test
    public void testInvalidGrade() {
        Course c = new Course("Java", 3, "Z");
        assertEquals("F", c.getLetterGrade()); // Default is F
        assertEquals(0.0, c.getGradePoint(), 0.01);
        
        Course cNull = new Course("Java", 3, null);
        assertEquals("F", cNull.getLetterGrade());
    }
    
    @Test
    public void testGradePoints() {
        assertEquals(3.0, new Course("T", 3, "B").getGradePoint(), 0.01);
        assertEquals(2.0, new Course("T", 3, "C").getGradePoint(), 0.01);
        assertEquals(1.0, new Course("T", 3, "D").getGradePoint(), 0.01);
        assertEquals(0.0, new Course("T", 3, "F").getGradePoint(), 0.01);
    }
}