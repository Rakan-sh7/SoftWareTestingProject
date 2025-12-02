package testingProject;

import static org.junit.Assert.*;
import org.junit.Test;

public class GradeCalculatorTest {

    GradeCalculator gc = new GradeCalculator();

    @Test
    public void testValidGrades() {
        assertEquals("A", gc.calculateLetterGrade(95));
        assertEquals("B", gc.calculateLetterGrade(85));
        assertEquals("C", gc.calculateLetterGrade(75));
        assertEquals("D", gc.calculateLetterGrade(65));
        assertEquals("F", gc.calculateLetterGrade(50));
    }

    @Test
    public void testBoundaries() {
        assertEquals("A", gc.calculateLetterGrade(90));
        assertEquals("B", gc.calculateLetterGrade(80)); // Boundary for B
        assertEquals("F", gc.calculateLetterGrade(0));
        assertEquals("A", gc.calculateLetterGrade(100));
    }

    @Test
    public void testInvalid() {
        assertEquals("Invalid", gc.calculateLetterGrade(-1));
        assertEquals("Invalid", gc.calculateLetterGrade(101));
    }
}