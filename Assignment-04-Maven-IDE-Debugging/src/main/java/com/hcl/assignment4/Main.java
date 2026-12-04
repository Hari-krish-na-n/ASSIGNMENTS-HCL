package com.hcl.assignment4;

/**
 * Entry point demonstrating StudentService, average calculation,
 * and a reproducible stack trace from invalid input.
 */
public class Main {

    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.addStudent(new Student(101, "Aarav Sharma", 85));
        service.addStudent(new Student(102, "Diya Nair", 90));
        service.addStudent(new Student(103, "Rohan Verma", 78));

        System.out.println("=== Student Records ===");
        service.getAllStudents().forEach(System.out::println);

        double average = service.calculateAverageMarks();
        System.out.printf("Average Marks: %.2f%n", average);

        System.out.println();
        System.out.println("=== Stack Trace Demonstration (Invalid Marks) ===");
        demonstrateInvalidMarksException();
    }

    private static void demonstrateInvalidMarksException() {
        try {
            new Student(104, "Invalid Student", -10);
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace(System.out);
        }
    }
}
