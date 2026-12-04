# Assignment 3 — Git Fundamentals and Collaboration

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 3
- **Assignment Title:** Git Fundamentals and Collaboration
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
1. Create a Java/Maven Student Record Application (`add`, `display`, `search by ID`), initialize a Git repository, add a meaningful `README.md`, and create an initial commit.
2. Create a feature branch (`feature/student-email`), add an `email` field to `Student`, commit, and merge back into `main`.
3. Deliberately create a merge conflict using two branches (`feature/update-readme` and `feature/update-description`), resolve it manually, and document the resolution.
4. Create a Java/Maven `.gitignore` excluding build and IDE files.
5. Connect to a GitHub remote repository (`origin`) and demonstrate both `git push` and `git pull`.

---

## 3. Objective
This assignment builds practical confidence with everyday Git and GitHub collaboration workflows: branching, non-destructive merging, diagnosing and resolving real merge conflicts, keeping build outputs untracked with `.gitignore`, and syncing work with a remote repository.

---

## 4. Approach
1. Build a simple console-based Maven Java 17 Student Record Application (`Student.java`, `StudentApp.java`, `StudentAppTest.java`).
2. Add `.gitignore` before staging so Maven `target/` output and IDE caches are never tracked.
3. Make an initial commit on `main`, then create `feature/student-email` to add and test the student email feature before merging back into `main`.
4. Branch `feature/update-readme` and `feature/update-description` from the same `main` commit, edit the exact same description line in `README.md`, merge one, and merge the second to trigger a real conflict, then resolve and document it.
5. Push `main` to `https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL.git`, push a README update from a second clone, and run `git pull origin main` to fetch it.

---

## 5. Implementation
Source folder: `Assignment-3/`

- **`src/main/java/student/Student.java`**: Stores `id`, `name`, `email`, and `marks` with validation and formatted `toString()`.
- **`src/main/java/student/StudentApp.java`**: Maintains an `ArrayList<Student>` and provides menu options for Add Student, Display All Students, Search Student by ID, and Exit, plus helper methods `addStudent`, `getAllStudents`, and `findStudentById`.
- **`src/test/java/student/StudentAppTest.java`**: Verifies adding students, rejecting duplicate IDs, listing records, and searching by existing and missing IDs.
- **`.gitignore`**: Excludes `target/`, `*.class`, `*.log`, `.idea/`, `*.iml`, `.classpath`, `.project`, `.settings/`, `.vscode/`, `.DS_Store`, `Thumbs.db`, `*.tmp`, and `*.bak`.
- **`GIT-MERGE-CONFLICT-REPORT.md`**: Records the exact conflict markers, Git output, and resolution steps.
- **`GIT-ASSIGNMENT-EXPLANATION.md`**: Explains the 10 core Git concepts with the commands used.

---

## 6. Execution and Output

### Verified Git Commit History on `ASSIGNMENTS-HCL` (`main`)
- `46e03f1` — `initial commit: student record application`
- `8352380` — `feat: add student email field` (on `feature/student-email`, merged at `3a094fc`)
- `eeaaefb` — `docs: update project description on feature/update-readme` (merged at `e9e3084`)
- `2e86b07` — `docs: update project description on feature/update-description`
- `0897540` — `merge: resolve README description conflict from feature/update-description`
- `b377819` — `docs: add merge conflict report and git explanation`
- `d6a110a` — `docs: add Git workflow and remote repo details to README` (remote commit fetched via `git pull`)
- `bf5c80b` — `chore: move Assignment 3 into Assignment-3 folder`

### Actual Merge Conflict Output Observed
```text
Auto-merging README.md
CONFLICT (content): Merge conflict in README.md
Automatic merge failed; fix conflicts and then commit the result.
```

### Actual Remote Push & Pull Observed (`origin` = `https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL.git`)
```text
To https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL.git
   0e7e03d..b377819  main -> main
```
```text
From https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL
 * branch            main       -> FETCH_HEAD
   b377819..d6a110a  main       -> origin/main
Updating b377819..d6a110a
Fast-forward
 Student-Record-Application/README.md | 7 +++++++
 1 file changed, 7 insertions(+)
```
*(Note: The folder was originally named `Student-Record-Application` during the workflow and later moved to `Assignment-3/` via `git mv` in commit `bf5c80b` to match `Assignment-1/` and `Assignment-2/`.)*

---

## 7. Testing and Verification
- Maven verification inside `Assignment-3/`: `mvn test package` → `BUILD SUCCESS` (`Tests run: 1, Failures: 0, Errors: 0, Skipped: 0`).
- Console demo verified adding two students (`101`, `102`), listing records, finding `102`, handling missing `999`, and exiting.
- `git status --ignored` confirmed `target/` is ignored and `git ls-files` confirmed no compiled `.class` or build artifacts are tracked.

---

## 8. Learning Reflection
Creating and resolving a real merge conflict showed me that Git conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`) are not errors to fear—they simply highlight two competing edits so a developer can combine them safely. Practicing `feature/` branches and remote `push`/`pull` also made collaborative workflows much clearer.

---

## 9. Conclusion
Assignment 3 is complete and verified. All five Git requirements—repository initialization with README, feature branching and merging, intentional conflict resolution, `.gitignore`, and remote push/pull—were executed and documented on GitHub.
