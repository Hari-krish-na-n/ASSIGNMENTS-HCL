# Assignment 04 — Maven, IDE, and Debugging

A Java 17 Maven Student Management project demonstrating the Maven build lifecycle, JUnit 5 `test`-scoped dependency management, debugging a logical defect, and analyzing a Java stack trace.

## Objectives
- Build a standard Maven Java project with `pom.xml` and JUnit 5 unit tests.
- Run and verify `mvn clean`, `mvn compile`, `mvn test`, and `mvn package`.
- Reproduce, debug, and fix a logical defect in average marks calculation.
- Generate and analyze a real Java exception stack trace.

## Concepts Covered
- Maven directory structure and `pom.xml`
- External test dependency (`junit-jupiter`, `<scope>test</scope>`)
- Maven lifecycle phases (`clean`, `compile`, `test`, `package`)
- Breakpoint debugging and variable inspection
- Reading Java stack traces

## Project Structure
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

## Technologies Used
- Java 17
- Apache Maven 3.10.0
- JUnit Jupiter 5.10.2 (`test` scope)

## How to Run
```bash
mvn clean
mvn compile
mvn test
mvn package
java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar
```

## Example Output
```text
=== Student Records ===
Student{id=101, name='Aarav Sharma', marks=85}
Student{id=102, name='Diya Nair', marks=90}
Student{id=103, name='Rohan Verma', marks=78}
Average Marks: 84.33
```

## Detailed Documentation
- [ASSIGNMENT-04.md](ASSIGNMENT-04.md) — Complete assignment submission report
- [debugging/DEBUGGING-REPORT.md](debugging/DEBUGGING-REPORT.md) — Logical defect reproduction, breakpoint steps, and fix
- [debugging/STACKTRACE-ANALYSIS.md](debugging/STACKTRACE-ANALYSIS.md) — Captured stack trace breakdown
