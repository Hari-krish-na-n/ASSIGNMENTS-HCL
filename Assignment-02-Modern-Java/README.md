# Assignment 02 — Modern Java (8–21)

A Java 17 Maven project demonstrating Stream analytics, `Optional` student lookups, Text Block (`"""`) formatted reporting, and `switch` expression grading.

## Objectives
- Calculate passed student count, highest mark, and average mark using Streams with empty-list safety.
- Safely search for students by ID using `Optional<Student>`.
- Format a summary report with Java Text Blocks (`"""`).
- Map numeric marks (`0–100`) to letter grades (`A–F`) using a `switch` expression.

## Concepts Covered
- Stream API (`filter`, `count`, `mapToInt`, `max`, `average`)
- `Optional<Student>` (`findFirst`, `ifPresentOrElse`, `orElse`)
- Java Text Blocks (`"""`) with `.formatted(...)`
- Java 17 `switch` expressions with validation
- JUnit 5 unit testing

## Project Structure
```text
Assignment-02-Modern-Java/
├── .gitignore
├── pom.xml
├── README.md
├── ASSIGNMENT-02.md
├── ONE-PAGE-EXPLANATION.md
├── sample-output.txt
└── src/
    ├── main/java/assignment2/
    │   ├── Student.java
    │   ├── StudentData.java
    │   ├── GradeCalculator.java
    │   ├── StudentAnalyticsService.java
    │   └── Assignment2App.java
    └── test/java/assignment2/
        └── Assignment2Test.java
```

## Technologies Used
- Java 17
- Apache Maven 3.10.0
- JUnit Jupiter 5.10.2

## How to Run
```bash
mvn clean test
mvn package
java -jar target/assignment-2-modern-java-1.0.0.jar
```

## Example Output
```text
Passed Students Count : 9
Highest Mark          : 94
Average Mark          : 66.58
Search ID 104 -> Found: Student{id=104, name='Sneha Iyer', marks=64}
Search ID 999 -> No student found with ID 999.
```

## Detailed Documentation
- [ASSIGNMENT-02.md](ASSIGNMENT-02.md) — Complete explanation of Stream pipelines, `Optional`, Text Blocks, and `switch` expressions
- [ONE-PAGE-EXPLANATION.md](ONE-PAGE-EXPLANATION.md) — Concise one-page trainer review notes
