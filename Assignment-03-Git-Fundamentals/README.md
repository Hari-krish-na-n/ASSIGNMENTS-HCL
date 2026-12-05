# Assignment 03 — Git Fundamentals and Collaboration

A console-based Java 17 Maven **Student Record Application** created to demonstrate Git initialization, branching, merging, intentional merge conflict resolution, `.gitignore`, and GitHub `push`/`pull` workflows.

## Objectives
- Initialize a Git repository with a meaningful README and `.gitignore`.
- Implement a feature on `feature/student-email` and merge it into `main`.
- Create and manually resolve a real merge conflict between `feature/update-readme` and `feature/update-description`.
- Connect to GitHub (`origin`) and demonstrate both `git push` and `git pull`.

## Concepts Covered
- `git init`, `git add`, `git commit`, `git log`
- Feature branching (`feature/student-email`) and merging
- Intentional merge conflict & manual resolution
- Java/Maven `.gitignore` exclusions
- Remote `git push` and `git pull`

## Project Structure
```text
Assignment-03-Git-Fundamentals/
├── README.md
├── ASSIGNMENT-03.md
├── GIT-MERGE-CONFLICT-REPORT.md
├── GIT-ASSIGNMENT-EXPLANATION.md
└── Student-Record-Application/
    ├── .gitignore
    ├── pom.xml
    └── src/
        ├── main/java/student/
        │   ├── Student.java
        │   └── StudentApp.java
        └── test/java/student/
            └── StudentAppTest.java
```

## Technologies Used
- Java 17
- Apache Maven 3.10.0
- JUnit Jupiter 5.10.2
- Git & GitHub

## How to Run
```bash
cd Student-Record-Application
mvn clean test
mvn package
java -jar target/student-record-application-1.0.0.jar
```

## Example Output
```text
=== Student Record Application ===

1. Add Student
2. Display All Students
3. Search Student by ID
4. Exit
Enter your choice: 1
Enter Student ID: 101
Enter Student Name: Aarav Sharma
Enter Student Email: aarav.sharma@example.com
Enter Marks (0-100): 88
Student added successfully: ID: 101 | Name: Aarav Sharma | Email: aarav.sharma@example.com | Marks: 88
```

## Detailed Documentation
- [ASSIGNMENT-03.md](ASSIGNMENT-03.md) — Complete Git workflow walkthrough, verified commands, and commit IDs
- [GIT-MERGE-CONFLICT-REPORT.md](GIT-MERGE-CONFLICT-REPORT.md) — Actual merge conflict markers, Git output, and resolution
- [GIT-ASSIGNMENT-EXPLANATION.md](GIT-ASSIGNMENT-EXPLANATION.md) — Simple beginner guide to all 10 Git concepts
