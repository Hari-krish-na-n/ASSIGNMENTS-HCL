# HCL Part A — Module-wise Assignments 1 & 2 (Student Analytics Application)

## Objectives

This project implements both **HCL Part A Module-wise Assignments** in a clean, beginner-friendly Maven Java 17 application:

1. **Assignment 1 — Functional Interfaces and Collections**
   - Create a `Student` model (`id`, `name`, `marks`) and store at least 10 students in an `ArrayList<Student>`.
   - Connect `Predicate<Student>`, `Function<Student, String>`, and `Consumer<String>` in a Stream pipeline (`filter` -> `map` -> `forEach`) to display passed students (`marks >= 50`).

2. **Assignment 2 — Modern Java (8–21)**
   - Build Stream pipelines using `filter()`, `count()`, `mapToInt()`, `max()`, and `average()` with safe empty-collection handling.
   - Use `Optional<Student>` (`findFirst()`, `ifPresentOrElse()`, `orElse()`) for null-safe student lookup by ID.
   - Format a multi-line console report using Java Text Blocks (`"""`).
   - Map marks to letter grades (`A`–`F`) using a Java 17 `switch` expression with `0–100` bounds validation.

---

## Project Structure

```text
Part-A-Module-Wise-Assignments/
├── .gitignore
├── pom.xml
├── README.md
├── ONE-PAGE-EXPLANATION.md
└── src/
    ├── main/
    │   └── java/
    │       └── student/
    │           ├── Student.java
    │           ├── StudentData.java
    │           ├── GradeCalculator.java
    │           ├── StudentService.java
    │           └── StudentApp.java
    └── test/
        └── java/
            └── student/
                └── StudentAnalyticsTest.java
```

---

## Java Version & Technologies

- **Target Java Release:** Java 17 (`<maven.compiler.release>17</maven.compiler.release>`)
- **Build Tool:** Apache Maven (`3.10.0` used during verification)
- **Runtime Used:** JDK 27 (compiled with `--release 17`)
- **Testing Framework:** JUnit 5 (`junit-jupiter` `5.10.2`)

---

## How to Compile, Test, and Run

From inside `Part-A-Module-Wise-Assignments`:

```bash
# Run unit tests
mvn clean test

# Package the executable JAR
mvn package

# Run the application
java -jar target/part-a-module-wise-assignments-1.0.0.jar
```

Or run directly from compiled classes:

```bash
mvn compile
java -cp target/classes student.StudentApp
```

---

## Features Implemented

- **`Student.java`**: Immutable model with constructor validation (`id > 0`, non-blank `name`, `0 <= marks <= 100`), getters, and `toString()`.
- **`StudentData.java`**: Populates an `ArrayList<Student>` with 12 realistic students covering all grades `A`–`F` and boundary marks (`49`, `50`).
- **`StudentService.java`**:
  - `Predicate<Student>` (`marks >= 50`), `Function<Student, String>` formatting, and `Consumer<String>` printing.
  - Stream analytics: `countPassedStudents()`, `findHighestMark()`, and `calculateAverageMark()` returning `OptionalInt`/`OptionalDouble` safely.
  - `findStudentById()` returning `Optional<Student>`.
  - `generateReport()` using Java Text Blocks (`"""`) with `.formatted(...)`.
- **`GradeCalculator.java`**: Uses a Java 17 arrow `switch` expression on `marks / 10` (`A`: 90–100, `B`: 80–89, `C`: 70–79, `D`: 60–69, `E`: 50–59, `F`: 0–49) and throws `IllegalArgumentException` for values outside `0–100`.
- **`StudentAnalyticsTest.java`**: 8 JUnit 5 tests verifying all functional pipelines, Stream calculations, `Optional` lookups, report output, grade mappings, and invalid-mark handling.

---

## Sample Console Output

Actual output from running `java -jar target/part-a-module-wise-assignments-1.0.0.jar`:

```text
=== Assignment 1: Functional Interfaces & Collections ===
Total students loaded in ArrayList: 12

Passed Students (Predicate >= 50 -> Function -> Consumer):
ID: 101 | Name: Aarav Sharma     | Marks:  94
ID: 102 | Name: Diya Nair        | Marks:  86
ID: 103 | Name: Rohan Verma      | Marks:  73
ID: 104 | Name: Sneha Iyer       | Marks:  64
ID: 105 | Name: Karthik Reddy    | Marks:  55
ID: 107 | Name: Vikram Patel     | Marks:  91
ID: 109 | Name: Siddharth Rao    | Marks:  50
ID: 110 | Name: Pooja Menon      | Marks:  78
ID: 112 | Name: Neha Gupta       | Marks:  82

=== Assignment 2.1: Stream Pipeline Analytics ===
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
