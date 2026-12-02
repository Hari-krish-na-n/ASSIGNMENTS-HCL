package student;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Provides functional-interface pipelines, Stream analytics, Optional lookups,
 * and Text Block report generation for Student collections.
 */
public class StudentService {

    public static final int PASSING_MARKS = 50;

    // Predicate<Student>: tests a condition and returns true for students scoring 50 or above.
    private static final Predicate<Student> IS_PASSED =
            student -> student.getMarks() >= PASSING_MARKS;

    // Function<Student, String>: transforms a Student object into a readable display String.
    private static final Function<Student, String> TO_DISPLAY_STRING =
            student -> String.format("ID: %d | Name: %-16s | Marks: %3d",
                    student.getId(), student.getName(), student.getMarks());

    /**
     * Filters passed students with a Predicate, formats them with a Function,
     * and prints each line using a Consumer.
     *
     * @param students list of students to process
     */
    public void printPassedStudents(List<Student> students) {
        // Consumer<String>: accepts a formatted string and performs an action (printing to console).
        Consumer<String> consolePrinter = System.out::println;
        processPassedStudents(students, consolePrinter);
    }

    /**
     * Runs the Predicate -> Function -> Consumer pipeline with a caller-supplied Consumer.
     *
     * @param students list of students to process
     * @param printer  Consumer that handles each formatted student string
     */
    public void processPassedStudents(List<Student> students, Consumer<String> printer) {
        if (students == null || students.isEmpty()) {
            printer.accept("No student records available.");
            return;
        }

        students.stream()
                .filter(IS_PASSED)
                .map(TO_DISPLAY_STRING)
                .forEach(printer);
    }

    /**
     * Counts the number of students who scored at least the passing mark (50).
     *
     * @param students list of students
     * @return count of passed students (0 if collection is null or empty)
     */
    public long countPassedStudents(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .filter(IS_PASSED)
                .count();
    }

    /**
     * Finds the highest mark among all students using mapToInt() and max().
     *
     * @param students list of students
     * @return OptionalInt containing the highest mark, or empty if no students exist
     */
    public OptionalInt findHighestMark(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return OptionalInt.empty();
        }
        return students.stream()
                .mapToInt(Student::getMarks)
                .max();
    }

    /**
     * Calculates the average mark across all students using mapToInt() and average().
     *
     * @param students list of students
     * @return OptionalDouble containing the average mark, or empty if no students exist
     */
    public OptionalDouble calculateAverageMark(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return OptionalDouble.empty();
        }
        return students.stream()
                .mapToInt(Student::getMarks)
                .average();
    }

    /**
     * Safely searches for a student by ID without returning null.
     *
     * @param students list of students
     * @param id       student ID to search for
     * @return Optional containing the matching Student if found, otherwise Optional.empty()
     */
    public Optional<Student> findStudentById(List<Student> students, int id) {
        if (students == null || students.isEmpty()) {
            return Optional.empty();
        }
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    /**
     * Generates a formatted summary report using Java Text Blocks (""").
     *
     * @param students list of students to include in the report
     * @return formatted multi-line report string
     */
    public String generateReport(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return """
                    ============================================================
                                  STUDENT ANALYTICS REPORT
                    ============================================================
                    No student records found.
                    ============================================================
                    """;
        }

        int totalStudents = students.size();
        long passedCount = countPassedStudents(students);
        long failedCount = totalStudents - passedCount;
        int highestMark = findHighestMark(students).orElse(0);
        double averageMark = calculateAverageMark(students).orElse(0.0);

        String studentRows = students.stream()
                .map(this::formatReportRow)
                .collect(Collectors.joining(System.lineSeparator()));

        return """
                ============================================================
                              STUDENT ANALYTICS REPORT
                ============================================================
                Total Students  : %d
                Passed (>= 50)  : %d
                Failed (< 50)   : %d
                Highest Mark    : %d
                Average Mark    : %.2f
                ------------------------------------------------------------
                ID    Name               Marks   Status   Grade
                ------------------------------------------------------------
                %s
                ============================================================
                """.formatted(
                totalStudents,
                passedCount,
                failedCount,
                highestMark,
                averageMark,
                studentRows
        );
    }

    private String formatReportRow(Student student) {
        String status = IS_PASSED.test(student) ? "PASS" : "FAIL";
        String grade = GradeCalculator.calculateGrade(student.getMarks());
        return String.format("%-5d %-18s %-7d %-8s %s",
                student.getId(), student.getName(), student.getMarks(), status, grade);
    }
}
