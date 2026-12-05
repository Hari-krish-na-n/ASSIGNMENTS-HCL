# Assignment 02 — Modern Java (8–21)

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 02
- **Assignment Title:** Modern Java (8–21)
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Build a Stream pipeline to calculate the number of passed students (`marks >= 50`), highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a Text Block-based (`"""`) formatted report.
4. Use a Java `switch` expression to map marks to grades (`A–F`).

---

## 3. Objective
This assignment builds practical experience with Modern Java features that make data aggregation, null safety, multi-line formatting, and multi-branch logic concise and less error-prone.

---

## 4. Approach
1. Reuse the validated `Student` model and 12-student `ArrayList` spanning all grades `A–F`.
2. Implement Stream aggregations (`countPassedStudents`, `findHighestMark`, `calculateAverageMark`) with null/empty collection checks.
3. Implement `findStudentById` returning `Optional<Student>` without unsafe `.get()` calls.
4. Implement `GradeCalculator.calculateGrade(int marks)` using a Java 17 `switch` expression on `marks / 10`.
5. Format the complete student analytics summary using a Java Text Block (`"""`).

---

## 5. Implementation
Source folder: `Assignment-02-Modern-Java/src/main/java/assignment2/`
- **`Student.java`** & **`StudentData.java`**: Validated student model and 12-record `ArrayList`.
- **`StudentAnalyticsService.java`**: Contains Stream analytics, `Optional` lookup, and Text Block report generation.
- **`GradeCalculator.java`**: Validates marks (`0–100`) and calculates grades (`A–F`).
- **`Assignment2App.java`**: Runs console demonstrations for every requirement.

---

## 6. Stream Operations
In `StudentAnalyticsService.java`:
- **`countPassedStudents(List<Student>)`**: `students.stream().filter(s -> s.getMarks() >= 50).count()` → `9`.
- **`findHighestMark(List<Student>)`**: `students.stream().mapToInt(Student::getMarks).max()` → `OptionalInt[94]`.
- **`calculateAverageMark(List<Student>)`**: `students.stream().mapToInt(Student::getMarks).average()` → `OptionalDouble[66.583...]`.
- **Empty Collection Safety:** Guard checks return `0`, `OptionalInt.empty()`, and `OptionalDouble.empty()`, and `Assignment2App` uses `.orElse(0)` / `.orElse(0.0)`.

---

## 7. Optional Handling
`findStudentById(List<Student> students, int id)` returns `Optional<Student>` via `.filter(s -> s.getId() == id).findFirst()`.
In `Assignment2App.demonstrateSearch(...)`:
- Uses `result.ifPresentOrElse(...)` to display either the found student (`104`) or a missing message (`999`).
- Uses `result.map(Student::getName).orElse("Unknown Student")` as a safe fallback without ever calling `.get()`.

---

## 8. Text Blocks
`StudentAnalyticsService.generateReport(List<Student>)` uses a Java Text Block (`""" ... """`) paired with `.formatted(...)` to display the report title, total students (`12`), passed (`9`), failed (`3`), highest mark (`94`), average mark (`66.58`), and each student's ID, name, marks, `PASS`/`FAIL` status, and grade.

---

## 9. Switch Expressions and Grade Mapping
In `GradeCalculator.calculateGrade(int marks)`:
- Rejects `< 0` or `> 100` by throwing `IllegalArgumentException`.
- Maps `int category = marks / 10;` using arrow syntax:
  ```java
  return switch (category) {
      case 10, 9 -> "A";
      case 8 -> "B";
      case 7 -> "C";
      case 6 -> "D";
      case 5 -> "E";
      default -> "F";
  };
  ```

| Marks Range | `marks / 10` Category | Grade |
|---|---|---|
| 90–100 | 9, 10 | A |
| 80–89 | 8 | B |
| 70–79 | 7 | C |
| 60–69 | 6 | D |
| 50–59 | 5 | E |
| 0–49 | 0–4 (`default`) | F |

---

## 10. Execution Instructions
```bash
mvn clean test
mvn package
java -jar target/assignment-2-modern-java-1.0.0.jar
```

---

## 11. Actual Output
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

*(Verified with `Assignment2Test.java`: `Tests run: 6, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`.)*

---

## 12. Learning Reflection
I learned how `mapToInt()` enables numeric reductions (`max()`, `average()`), how `Optional` prevents null-pointer bugs by making missing values explicit, how Text Blocks keep formatted reports clean, and how arrow `switch` expressions avoid fall-through errors.

---

## 13. Conclusion
Assignment 02 is complete and verified across all Stream, `Optional`, Text Block, and `switch` expression requirements with 6 passing JUnit 5 tests.
