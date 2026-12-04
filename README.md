# HCL Java Training — Part A Module-wise Assignments

**Author:** Hari Krishna  
**Repository:** [ASSIGNMENTS-HCL](https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL)  
**Tech Stack:** Java 17, Apache Maven, JUnit 5, Git & GitHub

---

## Overview

This repository contains the **HCL Part A — Module-wise Assignments** completed as standalone, beginner-friendly Maven projects. Each assignment is stored in its own folder with source code, JUnit 5 unit tests, sample outputs, and a concise explanation ready for trainer walkthroughs.

---

## Assignments Index

| Folder | Assignment | Key Concepts Covered | Links |
|---|---|---|---|
| `Assignment-1/` | **Assignment 1 — Functional Interfaces & Collections** | `Student` class, `ArrayList<Student>` (12 records), `Predicate<Student>`, `Function<Student, String>`, `Consumer<String>`, Stream filtering pipeline | [README](Assignment-1/README.md) · [Explanation](Assignment-1/ONE-PAGE-EXPLANATION.md) · [Output](Assignment-1/sample-output.txt) |
| `Assignment-2/` | **Assignment 2 — Modern Java (8–21)** | Stream analytics (`filter`, `count`, `mapToInt`, `max`, `average`), `Optional<Student>` (`ifPresentOrElse`, `orElse`), Java Text Blocks (`"""`), `switch` expression grading (`A–F`) | [README](Assignment-2/README.md) · [Explanation](Assignment-2/ONE-PAGE-EXPLANATION.md) · [Output](Assignment-2/sample-output.txt) |
| `Assignment-3/` | **Assignment 3 — Git Fundamentals & Collaboration** | Console Student Record App (`add`, `display`, `search`), `git init`, `feature/student-email` branch & merge, real merge conflict & resolution (`feature/update-readme` vs `feature/update-description`), `.gitignore`, `push` & `pull` | [README](Assignment-3/README.md) · [Conflict Report](Assignment-3/GIT-MERGE-CONFLICT-REPORT.md) · [Git Explanation](Assignment-3/GIT-ASSIGNMENT-EXPLANATION.md) |
| `Assignment-01-Modern-Java/` | **Earlier Modern Java Practice Module** | Java `record`, Streams API, `Optional`, Text Blocks, Switch Expressions | [README](Assignment-01-Modern-Java/README.md) |

---

## Clear Summary of Each Assignment

### 1. Assignment 1 — Functional Interfaces & Collections ([`Assignment-1`](Assignment-1/README.md))
- **Goal:** Store at least 10 `Student` objects (`id`, `name`, `marks`) in an `ArrayList<Student>` and process passed students (`marks >= 50`) using `java.util.function`.
- **How It Works:**
  1. **`Predicate<Student>`** tests whether `student.getMarks() >= 50`.
  2. **`Function<Student, String>`** converts each passing `Student` into a formatted string (`ID | Name | Marks`).
  3. **`Consumer<String>`** prints each formatted line (`System.out::println`).
  - Pipeline: `students.stream().filter(isPassed).map(toDisplayString).forEach(printer)` (9 passed out of 12).

### 2. Assignment 2 — Modern Java (8–21) ([`Assignment-2`](Assignment-2/README.md))
- **Goal:** Apply modern Java features for analytics, null-safe lookups, report formatting, and grade calculation.
- **How It Works:**
  1. **Stream Analytics:** Computes passed count (`9`), highest mark (`94`), and average (`66.58`) using `filter()`, `count()`, `mapToInt()`, `max()`, and `average()`, safely handling empty/null collections.
  2. **`Optional<Student>` Lookup:** `findStudentById()` returns `Optional<Student>` (avoiding `NullPointerException` and unsafe `.get()`) and uses `ifPresentOrElse()` and `orElse()`.
  3. **Text Blocks (`"""`):** Formats a clean multi-line student analytics report via `.formatted(...)`.
  4. **Switch Expression:** `GradeCalculator.calculateGrade(int marks)` validates `0–100` and maps marks to `A` (`90–100`), `B` (`80–89`), `C` (`70–79`), `D` (`60–69`), `E` (`50–59`), and `F` (`0–49`).

### 3. Assignment 3 — Git Fundamentals & Collaboration ([`Assignment-3`](Assignment-3/README.md))
- **Goal:** Demonstrate real Git workflows on a Maven console **Student Record Application** (add student, display all, search by ID).
- **Workflows Executed:**
  1. **Repository Setup & `.gitignore`:** Initialized Git (`main`), excluded build/IDE files (`target/`, `*.class`, `.idea/`, `.vscode/`), and created the initial commit.
  2. **Feature Branch & Merge:** Built the `email` field on `feature/student-email`, tested with Maven, and merged into `main`.
  3. **Intentional Merge Conflict & Resolution:** Modified the same description line in `README.md` on `feature/update-readme` and `feature/update-description`, triggered a real `CONFLICT (content)`, manually removed conflict markers, and documented the full output in [`GIT-MERGE-CONFLICT-REPORT.md`](Assignment-3/GIT-MERGE-CONFLICT-REPORT.md).
  4. **Remote Push & Pull:** Pushed to `origin main` and demonstrated a real `git pull origin main` from a remote commit.

---

## Repository Structure

```text
ASSIGNMENTS-HCL/
├── README.md
├── Assignment-01-Modern-Java/
├── Assignment-1/
│   ├── pom.xml
│   ├── README.md
│   ├── ONE-PAGE-EXPLANATION.md
│   ├── sample-output.txt
│   └── src/
├── Assignment-2/
│   ├── pom.xml
│   ├── README.md
│   ├── ONE-PAGE-EXPLANATION.md
│   ├── sample-output.txt
│   └── src/
└── Assignment-3/
    ├── pom.xml
    ├── .gitignore
    ├── README.md
    ├── GIT-MERGE-CONFLICT-REPORT.md
    ├── GIT-ASSIGNMENT-EXPLANATION.md
    └── src/
```

---

## How to Build, Test, and Run Any Assignment

```bash
# Run Assignment 1
cd Assignment-1
mvn clean test package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar

# Run Assignment 2
cd ../Assignment-2
mvn clean test package
java -jar target/assignment-2-modern-java-1.0.0.jar

# Run Assignment 3
cd ../Assignment-3
mvn clean test package
java -jar target/student-record-application-1.0.0.jar
```
