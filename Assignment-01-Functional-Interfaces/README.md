# Assignment 01 — Functional Interfaces and Collections

A Java 17 Maven application that stores 12 student records in an `ArrayList` and processes passing students (`marks >= 50`) using `Predicate`, `Function`, and `Consumer`.

## Objectives
- Model a `Student` with ID, name, and marks and store at least 10 students in a collection.
- Filter passing students with `Predicate<Student>`.
- Format matching records with `Function<Student, String>` and print them with `Consumer<String>`.

## Concepts Covered
- `ArrayList<Student>`
- `java.util.function.Predicate<Student>`
- `java.util.function.Function<Student, String>`
- `java.util.function.Consumer<String>`
- Stream pipeline (`stream().filter().map().forEach()`)
- JUnit 5 unit testing

## Project Structure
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

## Technologies Used
- Java 17
- Apache Maven 3.10.0
- JUnit Jupiter 5.10.2

## How to Run
```bash
mvn clean test
mvn package
java -jar target/assignment-1-functional-interfaces-1.0.0.jar
```

## Example Output
```text
Passed Students (marks >= 50 via Predicate -> Function -> Consumer):
ID: 101 | Name: Aarav Sharma     | Marks:  94
ID: 102 | Name: Diya Nair        | Marks:  86
ID: 103 | Name: Rohan Verma      | Marks:  73
...
```

## Detailed Documentation
- [ASSIGNMENT-01.md](ASSIGNMENT-01.md) — Full problem statement, code explanation, output, and reflection
- [ONE-PAGE-EXPLANATION.md](ONE-PAGE-EXPLANATION.md) — Quick one-page summary for trainer walkthrough
