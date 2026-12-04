package com.hcl.assignment4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for StudentService.
 */
class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService();
    }

    @Test
    void shouldAddAndRetrieveStudents() {
        service.addStudent(new Student(101, "Aarav Sharma", 85));
        service.addStudent(new Student(102, "Diya Nair", 90));

        assertEquals(2, service.getAllStudents().size());

        Optional<Student> found = service.findStudentById(102);
        assertTrue(found.isPresent());
        assertEquals("Diya Nair", found.orElseThrow().getName());
        assertTrue(service.findStudentById(999).isEmpty());
    }

    @Test
    void shouldRejectInvalidAndDuplicateStudents() {
        service.addStudent(new Student(101, "Aarav Sharma", 85));

        assertThrows(IllegalArgumentException.class, () -> service.addStudent(null));
        assertThrows(IllegalArgumentException.class,
                () -> service.addStudent(new Student(101, "Duplicate", 70)));
        assertThrows(IllegalArgumentException.class,
                () -> new Student(104, "Invalid Student", -10));
    }

    @Test
    void shouldCalculateExactAverageMarksWithDecimals() {
        service.addStudent(new Student(101, "Aarav Sharma", 85));
        service.addStudent(new Student(102, "Diya Nair", 90));
        service.addStudent(new Student(103, "Rohan Verma", 78));

        // 85 + 90 + 78 = 253 -> 253 / 3.0 = 84.333...
        assertEquals(84.33, service.calculateAverageMarks(), 0.01);
    }

    @Test
    void shouldReturnZeroAverageWhenEmpty() {
        assertEquals(0.0, service.calculateAverageMarks());
    }
}
