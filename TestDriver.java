package Driver;

import testingProject.GradeCalculator;

public class TestDriver {

    public static void main(String[] args) {
        GradeCalculator gc = new GradeCalculator();
        System.out.println("Starting Black-Box Testing (EP and BVA)...\n");

        // --- Equivalence Partitioning (EP) ---
        // Partition 1: Valid (0-100) -> Expect Grade
        // Partition 2: Invalid (<0 or >100) -> Expect "Invalid"
        runTestCase(gc, 95, "A", "EP-Valid-A");
        runTestCase(gc, -5, "Invalid", "EP-Invalid-Neg");
        runTestCase(gc, 105, "Invalid", "EP-Invalid-Pos");

        // --- Boundary Value Analysis (BVA) ---
        // Boundaries: -1, 0, 1 ... 59, 60 ... 89, 90 ... 100, 101
        
        // Invalid Lower Boundaries
        runTestCase(gc, -1, "Invalid", "BVA-Lower-Out");
        runTestCase(gc, 0, "F", "BVA-Lower-In");
        
        // F to D Boundary (60)
        runTestCase(gc, 59, "F", "BVA-F-Max");
        runTestCase(gc, 60, "D", "BVA-D-Min");
        
        // D to C Boundary (70)
        runTestCase(gc, 69, "D", "BVA-D-Max");
        runTestCase(gc, 70, "C", "BVA-C-Min");

        // C to B Boundary (80)
        runTestCase(gc, 79, "C", "BVA-C-Max");
        runTestCase(gc, 80, "B", "BVA-B-Min");
        
        // B to A Boundary (90)
        runTestCase(gc, 89, "B", "BVA-B-Max");
        runTestCase(gc, 90, "A", "BVA-A-Min");

        // Invalid Upper Boundaries
        runTestCase(gc, 100, "A", "BVA-Upper-In");
        runTestCase(gc, 101, "Invalid", "BVA-Upper-Out");
    }

    public static void runTestCase(GradeCalculator gc, int input, String expected, String testId) {
        String actual = gc.calculateLetterGrade(input);
        boolean pass = actual.equals(expected);
        System.out.printf("[%s] Input: %-3d | Expected: %-7s | Actual: %-7s | Result: %s%n", 
            testId, input, expected, actual, pass ? "PASS" : "FAIL");
    }
}