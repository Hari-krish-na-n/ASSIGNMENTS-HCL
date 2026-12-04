package com.hcl.assignment4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Manages student records and provides average marks calculation.
 */
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null.");
        }
        if (findStudentById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("Duplicate student ID: " + student.getId());
        }
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    public Optional<Student> findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    /**
     * Calculates the average marks of all stored students.
     * Returns 0.0 when no students are present.
     */
    public double calculateAverageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        int totalMarks = 0;
        for (Student student : students) {
            totalMarks += student.getMarks();
        }
        // Cast totalMarks to double so decimal precision is preserved during division.
        return (double) totalMarks / students.size();
    }
}
