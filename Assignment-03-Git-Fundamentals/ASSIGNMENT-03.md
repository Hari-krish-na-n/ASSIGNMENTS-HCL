# Assignment 03 — Git Fundamentals and Collaboration

## 1. Assignment Details
- **Assignment Number:** Part A — Assignment 03
- **Assignment Title:** Git Fundamentals and Collaboration
- **Student Name:** Hari Krishna
- **Registration Number:** `<Registration Number>`
- **Course / Training:** HCL Java Training

---

## 2. Problem Statement
Demonstrate core Git and GitHub workflows on a simple Java/Maven **Student Record Application** (`add`, `display`, `search by ID`):
1. Initialize a Git repository and add a meaningful README.
2. Create a feature branch, add a small feature (`email` field), commit, and merge into `main`.
3. Deliberately create a merge conflict between two branches, resolve it manually, and document it.
4. Configure a Java/Maven `.gitignore`.
5. Connect to a remote GitHub repository and demonstrate real `push` and `pull` operations.

---

## 3. Git Workflow Demonstrated (Verified Commands & Commit IDs)

1. **Repository Initialization & README Creation**
   - Initialized Git on `main`, created `README.md`, `pom.xml`, `.gitignore`, `Student.java`, `StudentApp.java`, and `StudentAppTest.java`.
   - Initial commit on `ASSIGNMENTS-HCL`: `46e03f1 initial commit: student record application` (standalone `Student-Record-Application` root commit: `713fa30`).

2. **Feature Branch Creation, Implementation & Merge (`feature/student-email`)**
   - Commands run:
     ```bash
     git checkout -b feature/student-email
     # Added email field to Student.java, StudentApp.java, StudentAppTest.java, and README.md
     git add .
     git commit -m "feat: add student email field"
     git checkout main
     git merge --no-ff feature/student-email -m "Merge branch 'feature/student-email'"
     ```
   - Verified commits: `8352380 feat: add student email field` merged into `main` at `3a094fc Merge branch 'feature/student-email'`.

3. **Deliberate Merge Conflict (`feature/update-readme` vs `feature/update-description`)**
   - Both branches were created from updated `main` and modified the exact same paragraph under `## Project Description` in `README.md`:
     - `eeaaefb docs: update project description on feature/update-readme` (merged into `main` at `e9e3084`)
     - `2e86b07 docs: update project description on feature/update-description`
   - Merging `feature/update-description` after `feature/update-readme` produced a real conflict:
     ```text
     Auto-merging Student-Record-Application/README.md
     CONFLICT (content): Merge conflict in Student-Record-Application/README.md
     Automatic merge failed; fix conflicts and then commit the result.
     ```

4. **Conflict Resolution**
   - Inspected `<<<<<<< HEAD`, `=======`, and `>>>>>>> feature/update-description` markers in `README.md`.
   - Combined both descriptions cleanly, removed all conflict markers, staged with `git add`, and completed the merge commit (`0897540 merge: resolve README description conflict from feature/update-description`).
   - Full output and markers are documented in [`GIT-MERGE-CONFLICT-REPORT.md`](GIT-MERGE-CONFLICT-REPORT.md).

5. **Java/Maven `.gitignore`**
   - Excluded `target/`, `*.class`, `*.log`, `.idea/`, `*.iml`, `.classpath`, `.project`, `.settings/`, `.vscode/`, `.DS_Store`, `Thumbs.db`, `*.tmp`, and `*.bak`.
   - Verified via `git status --ignored` (`target/` ignored, zero build artifacts tracked).

6. **Remote Connection, Push & Pull (`origin` = `https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL.git`)**
   - **Push (`git push -u origin main`):**
     ```text
     To https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL.git
        0e7e03d..b377819  main -> main
     ```
   - **Real Remote Update & Pull (`git pull origin main`):**
     - Committed `d6a110a docs: add Git workflow and remote repo details to README` from a second clone (`b377819..d6a110a main -> main`), then pulled:
     ```text
     From https://github.com/Hari-krish-na-n/ASSIGNMENTS-HCL
      * branch            main       -> FETCH_HEAD
        b377819..d6a110a  main       -> origin/main
     Updating b377819..d6a110a
     Fast-forward
      Student-Record-Application/README.md | 7 +++++++
      1 file changed, 7 insertions(+)
     ```

---

## 4. Application Build & Verification
- Inside `Assignment-03-Git-Fundamentals/Student-Record-Application/`:
  - `mvn test package` → `BUILD SUCCESS` (`Tests run: 1, Failures: 0, Errors: 0, Skipped: 0`).
  - Console demo verified adding students (`101`, `102`), listing records, searching `102` and `999`, and exiting.

---

## 5. Learning Reflection & Conclusion
Practicing real branching, merging, intentional conflict resolution, and remote `push`/`pull` showed how teams collaborate without overwriting each other's changes. All Assignment 03 requirements are complete and preserved under `Assignment-03-Git-Fundamentals/`.
