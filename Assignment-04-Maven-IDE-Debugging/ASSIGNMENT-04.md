# Assignment 4 — Maven, IDE, and Debugging

## 1. Assignment Number & Title
- **Assignment Number:** Part A — Assignment 4
- **Assignment Title:** Maven, IDE, and Debugging

## 2. Student Details
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

## 3. Problem Statement
1. Create a standard Maven Java project for a simple Student Management application (`Student` ID, name, marks; `StudentService` to add, retrieve, and validate records).
2. Add an external test dependency (`junit-jupiter`) to `pom.xml` with `test` scope and explain its purpose.
3. Execute and verify the Maven lifecycle phases: `mvn clean`, `mvn compile`, `mvn test`, and `mvn package`.
4. Introduce an intentional logical defect, document how to inspect and fix it with an IDE debugger, and verify the corrected result.
5. Generate and analyze a real Java stack trace.

## 4. Approach
1. Set up the Maven directory layout with `<maven.compiler.release>17</maven.compiler.release>` and `junit-jupiter` `5.10.2` (`<scope>test</scope>`).
2. Implement `Student` with range/blank validation, `StudentService` with duplicate protection and average calculation, and `Main` to demonstrate execution and stack trace printing.
3. Write `StudentServiceTest` with 4 unit tests covering CRUD, validation, empty state, and decimal average precision.
4. Intentionally introduce integer division in `calculateAverageMarks()`, observe the failing test and wrong console output, then fix it with `(double) totalMarks / students.size()` and re-run all Maven lifecycle phases.

## 5. Implementation
- `src/main/java/com/hcl/assignment4/Student.java`: Validates `id > 0`, non-blank `name`, and `0 <= marks <= 100`.
- `src/main/java/com/hcl/assignment4/StudentService.java`: Provides `addStudent()`, `getAllStudents()`, `findStudentById()`, and `calculateAverageMarks()`.
- `src/main/java/com/hcl/assignment4/Main.java`: Adds 3 sample students (`85`, `90`, `78`), prints the average (`84.33`), and calls `demonstrateInvalidMarksException()` to print an `IllegalArgumentException` stack trace safely.
- `src/test/java/com/hcl/assignment4/StudentServiceTest.java`: JUnit 5 test suite verifying behavior and edge cases.
- `pom.xml`: Configures `maven-compiler-plugin` (`3.13.0`), `maven-surefire-plugin` (`3.2.5`), `maven-jar-plugin` (`3.4.1`), and `junit-jupiter` (`5.10.2`, `test` scope).

## 6. Output / Test Evidence

### Maven Lifecycle Results (Observed After Fix)
- `mvn clean`: Deleted `target/` — `BUILD SUCCESS` (`1.723 s`)
- `mvn compile`: Compiled 3 source files with `javac [debug release 17]` — `BUILD SUCCESS` (`8.576 s`)
- `mvn test`: Executed `com.hcl.assignment4.StudentServiceTest` — `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` (`11.031 s`)
- `mvn package`: Built `target/assignment-04-maven-ide-debugging-1.0.0.jar` — `BUILD SUCCESS` (`12.402 s`)

### Actual Console Output (`java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar`)
```text
=== Student Records ===
Student{id=101, name='Aarav Sharma', marks=85}
Student{id=102, name='Diya Nair', marks=90}
Student{id=103, name='Rohan Verma', marks=78}
Average Marks: 84.33

=== Stack Trace Demonstration (Invalid Marks) ===
java.lang.IllegalArgumentException: Marks must be between 0 and 100: -10
	at com.hcl.assignment4.Student.<init>(Student.java:20)
	at com.hcl.assignment4.Main.demonstrateInvalidMarksException(Main.java:28)
	at com.hcl.assignment4.Main.main(Main.java:23)
```

## 7. Debugging Report
See [`debugging/DEBUGGING-REPORT.md`](debugging/DEBUGGING-REPORT.md) for the full report. Summary:
- **Defect:** Integer division `totalMarks / students.size()` dropped decimals (`253 / 3` returned `84.0` instead of `84.33`), failing `shouldCalculateExactAverageMarksWithDecimals`.
- **Fix:** Cast `totalMarks` to `(double)` at `StudentService.java:48`.
- **Breakpoint Guide:** Exact breakpoint at `StudentService.java:48` (or `44`) with Step Over, Step Into, Resume, and variable inspection steps for IntelliJ IDEA / VS Code.

## 8. Stack Trace Analysis
See [`debugging/STACKTRACE-ANALYSIS.md`](debugging/STACKTRACE-ANALYSIS.md) for the full breakdown. Summary:
- **Exception:** `java.lang.IllegalArgumentException: Marks must be between 0 and 100: -10`
- **Origin:** `Student.<init>(Student.java:20)` called from `Main.demonstrateInvalidMarksException(Main.java:28)`.

## 9. Learning Reflection
This assignment taught me how Maven separates compiling, testing, and packaging into predictable lifecycle phases, why test dependencies use `<scope>test</scope>`, how subtle arithmetic bugs like integer division show up in unit tests and debugger variable views, and how to trace an exception from the throwing line back to the caller using a stack trace.

## 10. Conclusion
Assignment 4 is complete and verified. All Maven lifecycle commands (`clean`, `compile`, `test`, `package`) succeed, all 4 JUnit 5 tests pass, the logical defect is fixed and documented, and the stack trace is captured and analyzed.
