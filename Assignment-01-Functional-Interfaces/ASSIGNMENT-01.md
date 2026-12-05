# Assignment 01 — Functional Interfaces and Collections

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 01
- **Assignment Title:** Functional Interfaces and Collections
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Create a `Student` class or record with student ID, name, and marks.
2. Store at least ten students in a collection.
3. Use `Predicate` to filter students who scored 50 or above.
4. Use `Function` to convert each student into a display string.
5. Use `Consumer` to print the results.

---

## 3. Objective
This assignment builds practical understanding of Java's core functional interfaces (`Predicate`, `Function`, `Consumer`) and how they work together inside a Stream pipeline over an `ArrayList`.

---

## 4. Approach
1. Create an immutable `Student` class with field validation (`id > 0`, non-blank `name`, `0 <= marks <= 100`).
2. Seed an `ArrayList<Student>` with 12 realistic students (9 passing, 3 failing, including boundary marks `49` and `50`).
3. Define `Predicate<Student>`, `Function<Student, String>`, and `Consumer<String>` in `StudentFilterService`.
4. Connect them via `students.stream().filter(...).map(...).forEach(...)`.
5. Verify behavior with JUnit 5 tests and console execution.

---

## 5. Project Structure
```text
Assignment-01-Functional-Interfaces/
├── .gitignore
├── pom.xml
├── README.md
├── ASSIGNMENT-01.md
├── ONE-PAGE-EXPLANATION.md
├── sample-output.txt
└── src/
    ├── main/java/assignment1/
    │   ├── Student.java
    │   ├── StudentData.java
    │   ├── StudentFilterService.java
    │   └── Assignment1App.java
    └── test/java/assignment1/
        └── Assignment1Test.java
```

---

## 6. Implementation Explanation
- **`Student.java`**: Stores `id`, `name`, and `marks`, exposes `getId()`, `getName()`, `getMarks()`, and overrides `toString()`.
- **`StudentData.java`**: `getSampleStudents()` populates and returns an `ArrayList<Student>` of 12 students (IDs `101`–`112`).
- **`StudentFilterService.java`**: Executes the filtering, formatting, and printing pipeline (`printPassedStudents` and `processPassedStudents`) with null/empty list safety.
- **`Assignment1App.java`**: Entry point that prints all 12 records followed by the passing students.

---

## 7. Functional Interfaces Used (Actual Source Code)

1. **`Predicate<Student>`** — tests a condition and returns `boolean`:
   ```java
   private static final Predicate<Student> IS_PASSED =
           student -> student.getMarks() >= PASSING_MARKS;
   ```
2. **`Function<Student, String>`** — transforms a `Student` into a display `String`:
   ```java
   private static final Function<Student, String> TO_DISPLAY_STRING =
           student -> String.format("ID: %d | Name: %-16s | Marks: %3d",
                   student.getId(), student.getName(), student.getMarks());
   ```
3. **`Consumer<String>`** — accepts a formatted string and prints it without returning a value:
   ```java
   Consumer<String> printLine = System.out::println;
   ```
4. **Stream Pipeline Execution:**
   ```java
   students.stream()
           .filter(IS_PASSED)
           .map(TO_DISPLAY_STRING)
           .forEach(consumer);
   ```

---

## 8. Execution Instructions
```bash
mvn clean test
mvn package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar
```

---

## 9. Actual Output
```text
=== Assignment 1: Functional Interfaces & Collections ===
Total students in ArrayList: 12

All Students:
Student{id=101, name='Aarav Sharma', marks=94}
Student{id=102, name='Diya Nair', marks=86}
Student{id=103, name='Rohan Verma', marks=73}
Student{id=104, name='Sneha Iyer', marks=64}
Student{id=105, name='Karthik Reddy', marks=55}
Student{id=106, name='Meera Joshi', marks=42}
Student{id=107, name='Vikram Patel', marks=91}
Student{id=108, name='Ananya Das', marks=35}
Student{id=109, name='Siddharth Rao', marks=50}
Student{id=110, name='Pooja Menon', marks=78}
Student{id=111, name='Arjun Kulkarni', marks=49}
Student{id=112, name='Neha Gupta', marks=82}

Passed Students (marks >= 50 via Predicate -> Function -> Consumer):
ID: 101 | Name: Aarav Sharma     | Marks:  94
ID: 102 | Name: Diya Nair        | Marks:  86
ID: 103 | Name: Rohan Verma      | Marks:  73
ID: 104 | Name: Sneha Iyer       | Marks:  64
ID: 105 | Name: Karthik Reddy    | Marks:  55
ID: 107 | Name: Vikram Patel     | Marks:  91
ID: 109 | Name: Siddharth Rao    | Marks:  50
ID: 110 | Name: Pooja Menon      | Marks:  78
ID: 112 | Name: Neha Gupta       | Marks:  82
```

---

## 10. Testing Evidence
JUnit 5 tests in `src/test/java/assignment1/Assignment1Test.java`:
- `datasetShouldContainAtLeastTenStudents` (verifies 12 students >= 10)
- `pipelineShouldFilterFormatAndConsumeOnlyPassedStudents` (verifies 9 passing rows and excludes failing students)
- `pipelineShouldHandleEmptyListSafely`
- Result: `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).

---

## 11. Learning Reflection
I learned how separating condition checking (`Predicate`), object transformation (`Function`), and output handling (`Consumer`) makes collection processing modular and easy to test without changing the original `ArrayList`.

---

## 12. Conclusion
Assignment 01 is complete and verified with 12 student records, working functional interface pipelines, captured console output, and 3 passing JUnit 5 tests.
