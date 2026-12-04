# Assignment 4 — Maven, IDE, and Debugging

A Maven-based Java 17 Student Management application demonstrating the Maven build lifecycle, JUnit 5 test dependency scope, intentional logical defect debugging, and Java stack trace analysis.

## Project Structure
```text
Assignment-04-Maven-IDE-Debugging/
├── .gitignore
├── pom.xml
├── README.md
├── ASSIGNMENT-04.md
├── src/
│   ├── main/java/com/hcl/assignment4/
│   │   ├── Student.java
│   │   ├── StudentService.java
│   │   └── Main.java
│   └── test/java/com/hcl/assignment4/
│       └── StudentServiceTest.java
└── debugging/
    ├── DEBUGGING-REPORT.md
    └── STACKTRACE-ANALYSIS.md
```

## External Dependency (`pom.xml`)
- **Dependency:** `org.junit.jupiter:junit-jupiter:5.10.2`
- **Why Required:** Provides `@Test`, `@BeforeEach`, and assertion methods (`assertEquals`, `assertThrows`, `assertTrue`) to write automated unit tests for `StudentService`.
- **Why `<scope>test</scope>`:** Restricts JUnit to test compilation and test execution (`mvn test`) so testing libraries are not bundled into the final production JAR.

## Maven Lifecycle Commands
| Command | Purpose | Verified Result |
|---|---|---|
| `mvn clean` | Deletes previous `target/` build output | `BUILD SUCCESS` |
| `mvn compile` | Compiles `src/main/java` (3 classes, Java 17) | `BUILD SUCCESS` |
| `mvn test` | Compiles tests and executes JUnit 5 suite | `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0` |
| `mvn package` | Runs tests and packages executable JAR in `target/` | `BUILD SUCCESS` |

## How to Build, Test, and Run
```bash
mvn clean
mvn compile
mvn test
mvn package
java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar
```

## Further Documentation
- [ASSIGNMENT-04.md](ASSIGNMENT-04.md) — Complete assignment submission report
- [debugging/DEBUGGING-REPORT.md](debugging/DEBUGGING-REPORT.md) — Logical defect reproduction, IDE breakpoint guide, and fix
- [debugging/STACKTRACE-ANALYSIS.md](debugging/STACKTRACE-ANALYSIS.md) — Real stack trace breakdown and analysis
