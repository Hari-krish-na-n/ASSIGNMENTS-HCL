# Assignment 1 — Functional Interfaces and Collections

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 1
- **Assignment Title:** Functional Interfaces and Collections
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Create a `Student` class or record with student ID, name, and marks.
2. Store at least ten students in a collection.
3. Use `Predicate` to filter students who scored 50 or above.
4. Use `Function` to convert each student into a readable display string.
5. Use `Consumer` to print the filtered and formatted results.

---

## 3. Objective
This assignment teaches how to combine Java collections (`ArrayList`) with built-in functional interfaces from `java.util.function` (`Predicate`, `Function`, and `Consumer`) inside a Stream pipeline to write clean, declarative data-processing code.

---

## 4. Approach
1. Model each student with an immutable `Student` class containing validated `id`, `name`, and `marks`.
2. Populate an `ArrayList<Student>` with 12 sample students covering both passing (`>= 50`) and failing (`< 50`) marks, including boundary values (`49` and `50`).
3. Define a `Predicate<Student>` (`marks >= 50`), a `Function<Student, String>` (formatter), and a `Consumer<String>` (`System.out::println`).
4. Connect them in a Stream pipeline: `students.stream().filter(IS_PASSED).map(TO_DISPLAY_STRING).forEach(consumer)`.
5. Verify the behavior using JUnit 5 tests and a console run.

---

## 5. Implementation
Source folder: `Assignment-1/src/main/java/assignment1/`

- **`Student.java`**: Stores `id`, `name`, and `marks` with constructor validation (`id > 0`, non-blank `name`, `0 <= marks <= 100`), getters (`getId()`, `getName()`, `getMarks()`), and `toString()`.
- **`StudentData.java`**: Provides `getSampleStudents()`, returning an `ArrayList<Student>` with 12 student records (IDs `101` to `112`).
- **`StudentFilterService.java`**:
  - `IS_PASSED` (`Predicate<Student>`): returns `true` when `student.getMarks() >= 50`.
  - `TO_DISPLAY_STRING` (`Function<Student, String>`): formats each student as `ID: <id> | Name: <name> | Marks: <marks>`.
  - `printPassedStudents(List<Student>)`: creates `Consumer<String> printLine = System.out::println;` and passes it to `processPassedStudents(List<Student>, Consumer<String>)`.
  - `processPassedStudents(...)`: safely handles `null` or empty lists, then runs `.stream().filter(IS_PASSED).map(TO_DISPLAY_STRING).forEach(consumer)`.
- **`Assignment1App.java`**: Loads the 12 students, prints all records, and invokes `service.printPassedStudents(students)`.

---

## 6. Execution and Output
Commands executed inside `Assignment-1/`:
```bash
mvn clean test
mvn package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar
```

Actual console output (saved in `Assignment-1/sample-output.txt`):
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

## 7. Testing and Verification
JUnit 5 test class: `Assignment-1/src/test/java/assignment1/Assignment1Test.java`
- `datasetShouldContainAtLeastTenStudents`: confirms 12 students are stored (`>= 10`).
- `pipelineShouldFilterFormatAndConsumeOnlyPassedStudents`: verifies 9 passing students are formatted and failing students (`Meera Joshi`, `Arjun Kulkarni`) are excluded.
- `pipelineShouldHandleEmptyListSafely`: verifies safe handling when given an empty list.
- Maven test run result: `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).

---

## 8. Learning Reflection
Through this assignment I learned the distinct role of each functional interface in `java.util.function`: `Predicate` checks a boolean condition, `Function` transforms an object into another type, and `Consumer` performs an action without returning a result. Chaining them with `stream().filter().map().forEach()` also showed how Stream pipelines process data without modifying the underlying `ArrayList`.

---

## 9. Conclusion
Assignment 1 is complete and verified. All 12 student records are stored in an `ArrayList`, passing students are filtered, formatted, and printed using `Predicate`, `Function`, and `Consumer`, and all 3 JUnit 5 unit tests pass.
