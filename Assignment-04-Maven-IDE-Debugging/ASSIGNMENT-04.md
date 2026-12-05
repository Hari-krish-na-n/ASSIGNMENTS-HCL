# Assignment 04 — Maven, IDE, and Debugging

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 04
- **Assignment Title:** Maven, IDE, and Debugging
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Create a standard Maven Java project with a Student Management application (student ID, name, marks, service methods, and basic validation).
2. Add an external dependency (`junit-jupiter`) to `pom.xml`, explain its `test` scope, and write unit tests.
3. Run and verify `mvn clean`, `mvn compile`, `mvn test`, and `mvn package`.
4. Demonstrate an intentional logical defect, document IDE breakpoint debugging steps, fix the bug, and re-verify.
5. Generate and analyze a real Java stack trace.

---

## 3. Objective
This assignment teaches how Maven structures, tests, and packages Java projects, how to isolate and fix silent logical defects using breakpoints and unit tests, and how to read Java stack traces efficiently.

---

## 4. Approach
1. Create the standard Maven layout with `<maven.compiler.release>17</maven.compiler.release>` and `junit-jupiter` (`5.10.2`).
2. Implement `Student`, `StudentService`, `Main`, and `StudentServiceTest`.
3. Reproduce an intentional integer-division defect in `calculateAverageMarks()`, verify the test failure (`84.0` vs `84.33`), fix it with `(double) totalMarks / students.size()`, and run all Maven lifecycle phases.
4. Capture and analyze a real `IllegalArgumentException` stack trace triggered by invalid marks (`-10`).

---

## 5. Maven Project Structure
```text
Assignment-04-Maven-IDE-Debugging/
├── .gitignore
├── pom.xml
├── README.md
├── ASSIGNMENT-04.md
├── debugging/
│   ├── DEBUGGING-REPORT.md
│   └── STACKTRACE-ANALYSIS.md
└── src/
    ├── main/java/com/hcl/assignment4/
    │   ├── Student.java
    │   ├── StudentService.java
    │   └── Main.java
    └── test/java/com/hcl/assignment4/
        └── StudentServiceTest.java
```

---

## 6. External Dependency Explanation
`pom.xml` configures **JUnit Jupiter**:
```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
    <scope>test</scope>
</dependency>
```
- **Why Required:** Provides `@Test`, `@BeforeEach`, and assertion utilities (`assertEquals`, `assertThrows`, `assertTrue`) to verify `StudentService` automatically.
- **Why `<scope>test</scope>`:** Makes JUnit available only during `testCompile` and `test` execution (`mvn test`) and excludes test libraries from the packaged runtime JAR (`target/assignment-04-maven-ide-debugging-1.0.0.jar`).

---

## 7. Implementation
- **`Student.java`**: Validates `id > 0`, non-blank `name`, and `0 <= marks <= 100`.
- **`StudentService.java`**: Stores students in an `ArrayList<Student>`, rejects `null` and duplicate IDs, supports `findStudentById()`, and computes `calculateAverageMarks()`.
- **`Main.java`**: Adds 3 students (`85`, `90`, `78`), prints the average (`84.33`), and calls `demonstrateInvalidMarksException()` to print a real stack trace safely.
- **`StudentServiceTest.java`**: 4 JUnit 5 tests covering add/retrieve, validation/duplicates, decimal average precision, and empty list behavior.

---

## 8. Build and Test Results
| Maven Command | Purpose | Verified Output |
|---|---|---|
| `mvn clean` | Removes previous `target/` build output | `BUILD SUCCESS` (`1.723 s`) |
| `mvn compile` | Compiles main source code (`3` files, Java 17) | `BUILD SUCCESS` (`8.576 s`) |
| `mvn test` | Compiles and executes JUnit 5 unit tests | `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` |
| `mvn package` | Packages compiled classes into JAR | `BUILD SUCCESS` (`12.402 s`) |

Console output from `java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar`:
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

---

## 9. Debugging Report
See [`debugging/DEBUGGING-REPORT.md`](debugging/DEBUGGING-REPORT.md).
- **Bug:** `totalMarks / students.size()` performed integer division (`253 / 3 = 84.0` instead of `84.33`), failing `shouldCalculateExactAverageMarksWithDecimals`.
- **Fix:** Cast `totalMarks` to `(double)` at `StudentService.java:48`.
- **IDE Breakpoint Guide:** Exact breakpoint lines (`44` and `48`), Step Over / Step Into / Resume instructions, and expected variable values (`totalMarks = 253`, `students.size() = 3`).

---

## 10. Stack Trace Analysis
See [`debugging/STACKTRACE-ANALYSIS.md`](debugging/STACKTRACE-ANALYSIS.md).
- **Exception:** `java.lang.IllegalArgumentException: Marks must be between 0 and 100: -10`
- **Origin:** `Student.<init>(Student.java:20)` invoked from `Main.demonstrateInvalidMarksException(Main.java:28)` and `Main.main(Main.java:23)`.

---

## 11. Learning Reflection
I learned how Maven standardizes build phases, why test dependencies use `<scope>test</scope>`, how unit tests expose silent truncation bugs like integer division, and how to trace exceptions from the throwing line down to the caller.

---

## 12. Conclusion
Assignment 04 is complete and verified. All Maven lifecycle commands pass, all 4 JUnit 5 tests pass, the logical defect is resolved, and both debugging and stack trace reports are documented.
