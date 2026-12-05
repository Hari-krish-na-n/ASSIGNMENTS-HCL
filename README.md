# HCL Java Training — Student Assignments

## About This Repository
This repository contains my **HCL Java Training (Part A)** assignments, Maven-based Java implementations, automated JUnit 5 tests, and learning documentation completed as part of HCL placement preparation. Each assignment lives in its own cleanly organized folder with a concise README and a detailed `ASSIGNMENT-XX.md` walkthrough.

---

## Assignment Overview

| No. | Assignment | Topics | Status |
|---|---|---|---|
| 01 | Functional Interfaces and Collections | `Predicate`, `Function`, `Consumer`, Collections | Completed |
| 02 | Modern Java (8–21) | Streams, `Optional`, Text Blocks, Switch Expressions | Completed |
| 03 | Git Fundamentals and Collaboration | Git, Branches, Merge, Conflicts, `.gitignore`, Remote | Completed |
| 04 | Maven, IDE, and Debugging | Maven, JUnit, Debugging, Stack Traces | Completed |

---

## Repository Structure

```text
ASSIGNMENTS-HCL/
│
├── README.md
├── .gitignore
│
├── Assignment-01-Functional-Interfaces/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/
│   ├── README.md
│   ├── ASSIGNMENT-01.md
│   ├── ONE-PAGE-EXPLANATION.md
│   └── sample-output.txt
│
├── Assignment-02-Modern-Java/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/
│   ├── README.md
│   ├── ASSIGNMENT-02.md
│   ├── ONE-PAGE-EXPLANATION.md
│   └── sample-output.txt
│
├── Assignment-03-Git-Fundamentals/
│   ├── Student-Record-Application/
│   │   ├── pom.xml
│   │   ├── .gitignore
│   │   └── src/
│   ├── GIT-MERGE-CONFLICT-REPORT.md
│   ├── GIT-ASSIGNMENT-EXPLANATION.md
│   ├── README.md
│   └── ASSIGNMENT-03.md
│
├── Assignment-04-Maven-IDE-Debugging/
│   ├── pom.xml
│   ├── .gitignore
│   ├── src/
│   ├── debugging/
│   │   ├── DEBUGGING-REPORT.md
│   │   └── STACKTRACE-ANALYSIS.md
│   ├── README.md
│   └── ASSIGNMENT-04.md
│
└── archive/
    └── Assignment-01-Modern-Java/   (Earlier combined Java 21 record prototype preserved for history)
```

---

## Assignment Details

### Assignment 01 — Functional Interfaces and Collections
- **Description:** Stores 12 student records in an `ArrayList<Student>` and uses `Predicate<Student>`, `Function<Student, String>`, and `Consumer<String>` in a Stream pipeline to filter, format, and print students who scored 50 or above.
- **Important Concepts:** `ArrayList`, `Predicate`, `Function`, `Consumer`, Stream `filter()` / `map()` / `forEach()`, JUnit 5.
- **Links:** [README](Assignment-01-Functional-Interfaces/README.md) · [Detailed Assignment Doc](Assignment-01-Functional-Interfaces/ASSIGNMENT-01.md)

### Assignment 02 — Modern Java (8–21)
- **Description:** Calculates passed student count, highest mark, and average mark via Streams, safely searches students by ID using `Optional<Student>`, builds a formatted Text Block (`"""`) report, and maps marks to letter grades (`A–F`) with a `switch` expression.
- **Important Concepts:** `mapToInt()`, `max()`, `average()`, `Optional` (`ifPresentOrElse`, `orElse`), Text Blocks, Java 17 `switch` expressions.
- **Links:** [README](Assignment-02-Modern-Java/README.md) · [Detailed Assignment Doc](Assignment-02-Modern-Java/ASSIGNMENT-02.md)

### Assignment 03 — Git Fundamentals and Collaboration
- **Description:** Console-based Java/Maven Student Record Application used to practice Git initialization, feature branching (`feature/student-email`), merging, intentional merge conflict resolution (`feature/update-readme` vs `feature/update-description`), `.gitignore`, and GitHub `push`/`pull`.
- **Important Concepts:** Commits, branching, merging, resolving `<<<<<<<` / `=======` / `>>>>>>>` conflict markers, `.gitignore`, remote collaboration.
- **Links:** [README](Assignment-03-Git-Fundamentals/README.md) · [Detailed Assignment Doc](Assignment-03-Git-Fundamentals/ASSIGNMENT-03.md) · [Merge Conflict Report](Assignment-03-Git-Fundamentals/GIT-MERGE-CONFLICT-REPORT.md)

### Assignment 04 — Maven, IDE, and Debugging
- **Description:** Student Management Maven project demonstrating the Maven build lifecycle (`clean`, `compile`, `test`, `package`), JUnit 5 `test`-scoped dependency setup, debugging and fixing an integer-division defect, and analyzing an `IllegalArgumentException` stack trace.
- **Important Concepts:** Maven lifecycle phases, dependency scopes, unit testing, IDE breakpoint workflow, reading stack traces.
- **Links:** [README](Assignment-04-Maven-IDE-Debugging/README.md) · [Detailed Assignment Doc](Assignment-04-Maven-IDE-Debugging/ASSIGNMENT-04.md) · [Debugging Report](Assignment-04-Maven-IDE-Debugging/debugging/DEBUGGING-REPORT.md) · [Stack Trace Analysis](Assignment-04-Maven-IDE-Debugging/debugging/STACKTRACE-ANALYSIS.md)

---

## Technologies Used
- Java (target release Java 17; compiled and verified on JDK 27; `archive/Assignment-01-Modern-Java` targets Java 21)
- Apache Maven 3.10.0
- JUnit Jupiter 5.10.2 (`test` scope)
- Git & GitHub

---

## How to Use This Repository
Navigate into any assignment folder (`Student-Record-Application` inside `Assignment-03-Git-Fundamentals`) and run Maven commands:

```bash
# Assignment 01
cd Assignment-01-Functional-Interfaces
mvn clean test package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar

# Assignment 02
cd ../Assignment-02-Modern-Java
mvn clean test package
java -jar target/assignment-2-modern-java-1.0.0.jar

# Assignment 03
cd ../Assignment-03-Git-Fundamentals/Student-Record-Application
mvn clean test package
java -jar target/student-record-application-1.0.0.jar

# Assignment 04
cd ../../Assignment-04-Maven-IDE-Debugging
mvn clean compile test package
java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar
```

---

## Learning Outcomes
- Writing clean, declarative Java collection pipelines using functional interfaces and Streams.
- Handling absent values safely with `Optional` and simplifying formatting and branching with Text Blocks and `switch` expressions.
- Collaborating with Git branches, resolving merge conflicts, excluding build artifacts via `.gitignore`, and syncing with GitHub remotes.
- Building, testing, packaging, debugging logical defects, and interpreting stack traces in Maven projects.

---

## Author
- **Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Email:** `<Email Address>`
- **Training Program:** HCL Java Training
- **GitHub Repository:** [https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL](https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL)
