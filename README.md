# HCL Java Training — Student Assignments

## 1. About
This repository contains my **HCL Java Training (Part A)** assignments, Maven-based Java implementations, unit tests, and learning documentation. Each assignment is organized in its own folder with source code, sample outputs, and a clear explanation written for trainer and recruiter review.

---

## 2. Assignment Overview

| Assignment | Title | Topics Covered | Status |
|---|---|---|---|
| Assignment 1 | Functional Interfaces and Collections | `Student` model, `ArrayList`, `Predicate`, `Function`, `Consumer` | Completed |
| Assignment 2 | Modern Java (8–21) | Streams, `Optional`, Text Blocks, `switch` Expressions | Completed |
| Assignment 3 | Git Fundamentals and Collaboration | Git, Branches, Merge, Conflict Resolution, `.gitignore`, Remote Push & Pull | Completed |
| Assignment 4 | Maven, IDE, and Debugging | Maven Lifecycle, JUnit 5 (`test` scope), Logical Defect Debugging, Stack Trace Analysis | Completed |

*(Note: `Assignment-01-Modern-Java/` is preserved from an earlier combined Modern Java practice submission.)*

---

## 3. Repository Structure

```text
ASSIGNMENTS-HCL/
├── .gitignore
├── README.md
│
├── Assignment-1/
│   ├── pom.xml
│   ├── .gitignore
│   ├── ASSIGNMENT-01.md
│   ├── README.md
│   ├── ONE-PAGE-EXPLANATION.md
│   ├── sample-output.txt
│   └── src/
│
├── Assignment-2/
│   ├── pom.xml
│   ├── .gitignore
│   ├── ASSIGNMENT-02.md
│   ├── README.md
│   ├── ONE-PAGE-EXPLANATION.md
│   ├── sample-output.txt
│   └── src/
│
├── Assignment-3/
│   ├── pom.xml
│   ├── .gitignore
│   ├── ASSIGNMENT-03.md
│   ├── README.md
│   ├── GIT-MERGE-CONFLICT-REPORT.md
│   ├── GIT-ASSIGNMENT-EXPLANATION.md
│   └── src/
│
├── Assignment-04-Maven-IDE-Debugging/
│   ├── pom.xml
│   ├── .gitignore
│   ├── ASSIGNMENT-04.md
│   ├── README.md
│   ├── debugging/
│   │   ├── DEBUGGING-REPORT.md
│   │   └── STACKTRACE-ANALYSIS.md
│   └── src/
│
└── Assignment-01-Modern-Java/
    ├── pom.xml
    ├── README.md
    ├── results/
    └── src/
```

---

## 4. Individual Assignment Details

### Assignment 1 — Functional Interfaces and Collections
- **Description:** Stores 12 student records in an `ArrayList<Student>` and uses `Predicate<Student>`, `Function<Student, String>`, and `Consumer<String>` in a Stream pipeline to filter, format, and print passing students (`marks >= 50`).
- **Concepts Learned:** `java.util.function` interfaces, Stream `filter()` / `map()` / `forEach()`, JUnit 5 testing.
- **Documentation:** [ASSIGNMENT-01.md](Assignment-1/ASSIGNMENT-01.md) · [ONE-PAGE-EXPLANATION.md](Assignment-1/ONE-PAGE-EXPLANATION.md)
- **Project Folder:** [Assignment-1/](Assignment-1/)

### Assignment 2 — Modern Java (8–21)
- **Description:** Calculates passed student count, highest mark, and average mark using Streams, searches students safely with `Optional<Student>`, builds a formatted report with Java Text Blocks (`"""`), and maps marks (`0–100`) to grades (`A–F`) via a `switch` expression.
- **Concepts Learned:** `mapToInt()`, `max()`, `average()`, `Optional` (`ifPresentOrElse`, `orElse`), Text Blocks, Java 17 `switch` expressions.
- **Documentation:** [ASSIGNMENT-02.md](Assignment-2/ASSIGNMENT-02.md) · [ONE-PAGE-EXPLANATION.md](Assignment-2/ONE-PAGE-EXPLANATION.md)
- **Project Folder:** [Assignment-2/](Assignment-2/)

### Assignment 3 — Git Fundamentals and Collaboration
- **Description:** Console-based Maven Student Record Application (`add`, `display`, `search by ID`) used to practice repository initialization, `.gitignore`, feature branching (`feature/student-email`), deliberate merge conflict resolution (`feature/update-readme` vs `feature/update-description`), and GitHub `push`/`pull`.
- **Concepts Learned:** Git commits, branching and merging, resolving conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`), `.gitignore`, remote collaboration.
- **Documentation:** [ASSIGNMENT-03.md](Assignment-3/ASSIGNMENT-03.md) · [GIT-MERGE-CONFLICT-REPORT.md](Assignment-3/GIT-MERGE-CONFLICT-REPORT.md) · [GIT-ASSIGNMENT-EXPLANATION.md](Assignment-3/GIT-ASSIGNMENT-EXPLANATION.md)
- **Project Folder:** [Assignment-3/](Assignment-3/)

### Assignment 4 — Maven, IDE, and Debugging
- **Description:** Student Management Maven project demonstrating the Maven build lifecycle (`clean`, `compile`, `test`, `package`), JUnit 5 `test`-scoped dependency, fixing an integer-division defect in `calculateAverageMarks()`, and analyzing a real `IllegalArgumentException` stack trace.
- **Concepts Learned:** Maven lifecycle phases, dependency scopes, unit testing, breakpoint debugging workflow, reading Java stack traces.
- **Documentation:** [ASSIGNMENT-04.md](Assignment-04-Maven-IDE-Debugging/ASSIGNMENT-04.md) · [DEBUGGING-REPORT.md](Assignment-04-Maven-IDE-Debugging/debugging/DEBUGGING-REPORT.md) · [STACKTRACE-ANALYSIS.md](Assignment-04-Maven-IDE-Debugging/debugging/STACKTRACE-ANALYSIS.md)
- **Project Folder:** [Assignment-04-Maven-IDE-Debugging/](Assignment-04-Maven-IDE-Debugging/)

---

## 5. Technologies Used
- **Java:** Target release Java 17 (compiled and executed on JDK 27 during verification)
- **Build Tool:** Apache Maven 3.10.0
- **Testing Framework:** JUnit Jupiter 5.10.2 (`test` scope)
- **Version Control:** Git & GitHub

---

## 6. How to Run

Each assignment is an independent Maven project:

```bash
# Assignment 1
cd Assignment-1
mvn clean test package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar

# Assignment 2
cd ../Assignment-2
mvn clean test package
java -jar target/assignment-2-modern-java-1.0.0.jar

# Assignment 3
cd ../Assignment-3
mvn clean test package
java -jar target/student-record-application-1.0.0.jar

# Assignment 4
cd ../Assignment-04-Maven-IDE-Debugging
mvn clean compile test package
java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar
```

---

## 7. Learning Outcomes
- Writing cleaner, declarative Java collection processing using functional interfaces and Streams.
- Avoiding null-pointer bugs with `Optional` and simplifying formatting/branching using Text Blocks and `switch` expressions.
- Managing feature branches, resolving real merge conflicts, and collaborating safely with Git and GitHub.
- Building, testing, packaging, debugging logical defects, and interpreting stack traces in Maven Java projects.

---

## 8. Author
- **Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Training Program:** HCL Java Training
- **GitHub Repository:** [https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL](https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL)
