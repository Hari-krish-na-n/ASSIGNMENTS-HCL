# Assignment 2 — Modern Java (8–21)

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 2
- **Assignment Title:** Modern Java (8–21)
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Build a Stream pipeline to calculate the number of passed students (`marks >= 50`), highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a Text Block-based (`"""`) formatted report.
4. Use a Java `switch` expression to map numeric marks to letter grades (`A–F`).

---

## 3. Objective
This assignment builds fluency with Modern Java features across Java 8 to Java 17+: Stream primitive aggregations, `Optional` for null-safe lookups, Text Blocks for clean multi-line formatting, and arrow-syntax `switch` expressions for concise, bug-free branching.

---

## 4. Approach
1. Reuse the validated `Student` model and 12-student `ArrayList` covering all grade ranges (`A–F`).
2. Implement Stream analytics methods (`countPassedStudents`, `findHighestMark`, `calculateAverageMark`) with null/empty collection checks.
3. Implement `findStudentById` returning `Optional<Student>` and demonstrate `ifPresentOrElse()` and `orElse()` without calling unsafe `.get()`.
4. Use a Java `switch` expression on `marks / 10` inside `GradeCalculator` with `0–100` validation.
5. Format the summary and per-student rows using a Java Text Block (`""" ... """`) and `.formatted(...)`.

---

## 5. Implementation
Source folder: `Assignment-2/src/main/java/assignment2/`

- **`Student.java` & `StudentData.java`**: Validated `Student` model and 12-student sample `ArrayList`.
- **`GradeCalculator.java`**:
  - `calculateGrade(int marks)`: throws `IllegalArgumentException` if `marks < 0 || marks > 100`, computes `int category = marks / 10`, and uses a Java 17 `switch` expression:
    - `10, 9 -> "A"` (`90–100`)
    - `8 -> "B"` (`80–89`)
    - `7 -> "C"` (`70–79`)
    - `6 -> "D"` (`60–69`)
    - `5 -> "E"` (`50–59`)
    - `default -> "F"` (`0–49`)
- **`StudentAnalyticsService.java`**:
  - `countPassedStudents(List<Student>)`: uses `filter(s -> s.getMarks() >= 50).count()`.
  - `findHighestMark(List<Student>)`: uses `mapToInt(Student::getMarks).max()` returning `OptionalInt`.
  - `calculateAverageMark(List<Student>)`: uses `mapToInt(Student::getMarks).average()` returning `OptionalDouble`.
  - `findStudentById(List<Student>, int id)`: uses `filter(...).findFirst()` returning `Optional<Student>`.
  - `generateReport(List<Student>)`: builds a formatted report using Java Text Blocks (`"""`) showing totals, passed/failed counts, highest mark, average mark, and individual rows with status and grade.
- **`Assignment2App.java`**: Demonstrates Stream analytics, empty-list safety, `Optional` search (`104` found, `999` missing), the Text Block report, all 6 grades (`A–F`), and invalid marks (`-5`, `105`).

---

## 6. Execution and Output
Commands executed inside `Assignment-2/`:
```bash
mvn clean test
mvn package
java -jar target/assignment-2-modern-java-1.0.0.jar
```

Actual console output (saved in `Assignment-2/sample-output.txt`):
```text
=== Assignment 2.1: Stream Pipeline Analytics ===
Total Students        : 12
Passed Students Count : 9
Highest Mark          : 94
Average Mark          : 66.58
Empty List Check      : passed=0, highest=0, average=0.0

=== Assignment 2.2: Optional Student Search ===
Search ID 104 -> Found: Student{id=104, name='Sneha Iyer', marks=64}
Search ID 104 (orElse fallback) -> Sneha Iyer
Search ID 999 -> No student found with ID 999.
Search ID 999 (orElse fallback) -> Unknown Student

=== Assignment 2.3: Text-Block-Based Report ===
============================================================
              STUDENT ANALYTICS REPORT
============================================================
Total Students  : 12
Passed (>= 50)  : 9
Failed (< 50)   : 3
Highest Mark    : 94
Average Mark    : 66.58
------------------------------------------------------------
ID    Name               Marks   Status   Grade
------------------------------------------------------------
101   Aarav Sharma       94      PASS     A
102   Diya Nair          86      PASS     B
103   Rohan Verma        73      PASS     C
104   Sneha Iyer         64      PASS     D
105   Karthik Reddy      55      PASS     E
106   Meera Joshi        42      FAIL     F
107   Vikram Patel       91      PASS     A
108   Ananya Das         35      FAIL     F
109   Siddharth Rao      50      PASS     E
110   Pooja Menon        78      PASS     C
111   Arjun Kulkarni     49      FAIL     F
112   Neha Gupta         82      PASS     B
============================================================

=== Assignment 2.4: Switch Expression Grade Mapping ===
Marks: 95 -> Grade: A
Marks: 84 -> Grade: B
Marks: 72 -> Grade: C
Marks: 61 -> Grade: D
Marks: 50 -> Grade: E
Marks: 42 -> Grade: F
Invalid marks check (-5): Invalid marks: -5. Marks must be between 0 and 100.
Invalid marks check (105): Invalid marks: 105. Marks must be between 0 and 100.
```

---

## 7. Testing and Verification
JUnit 5 test class: `Assignment-2/src/test/java/assignment2/Assignment2Test.java`
- `streamPipelineShouldCalculatePassedCountHighestAndAverage`: verifies passed count (`9`), highest (`94`), and average (`66.58`).
- `streamPipelineShouldHandleEmptyAndNullListsSafely`: verifies empty and `null` inputs do not throw exceptions.
- `optionalSearchShouldHandleExistingAndMissingIds`: verifies `ID 104` present and `ID 999` absent with `.orElse("Unknown")`.
- `textBlockReportShouldContainSummaryAndStudentGrades`: verifies summary stats and student entries in the generated report.
- `switchExpressionShouldMapAllSixGrades`: verifies all boundary marks for `A` through `F`.
- `switchExpressionShouldRejectInvalidMarks`: verifies `IllegalArgumentException` for `-1` and `101`.
- Maven test run result: `Tests run: 6, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).

---

## 8. Learning Reflection
Working through Assignment 2 showed how `mapToInt()` bridges object streams to numeric `max()` and `average()` calculations cleanly, and why `Optional` is much safer than returning `null`. Text Blocks also made formatted console reports much easier to read and maintain than string concatenation with `\n`, while arrow `switch` expressions removed `break` boilerplate.

---

## 9. Conclusion
Assignment 2 is complete and verified. Stream analytics, empty-collection safety, `Optional` search, Text Block reporting, and `switch` expression grade mapping are all implemented and verified with 6 passing JUnit 5 tests.
