# Stack Trace Analysis — Invalid Student Marks Exception

## 1. How to Read a Java Stack Trace
A Java stack trace prints from the **top down**:
1. **Top line:** Exception class name (`java.lang.IllegalArgumentException`) and error message.
2. **First `at ...` frame:** Exact class, method/constructor, file name, and line number where the exception was thrown.
3. **Lower `at ...` frames:** The chain of callers that led to that line, ending at the entry point (`Main.main`).

---

## 2. Actual Stack Trace Captured
Running `java -jar target/assignment-04-maven-ide-debugging-1.0.0.jar` produced:
```text
java.lang.IllegalArgumentException: Marks must be between 0 and 100: -10
	at com.hcl.assignment4.Student.<init>(Student.java:20)
	at com.hcl.assignment4.Main.demonstrateInvalidMarksException(Main.java:28)
	at com.hcl.assignment4.Main.main(Main.java:23)
```

---

## 3. Stack Trace Breakdown
- **Exception Type:** `java.lang.IllegalArgumentException`
- **Error Message:** `Marks must be between 0 and 100: -10`
- **Originating Class & Method:** `com.hcl.assignment4.Student` constructor (`<init>`)
- **Originating File & Line:** `Student.java:20`
- **Caller Chain:**
  - `Main.main(Main.java:23)` called `demonstrateInvalidMarksException()`
  - `Main.demonstrateInvalidMarksException(Main.java:28)` called `new Student(104, "Invalid Student", -10)`
  - `Student.<init>(Student.java:20)` threw the exception

---

## 4. Root Cause
The caller passed `-10` as the `marks` argument when constructing `Student`, violating the valid range (`0` to `100`).

---

## 5. Next Debugging Step
1. Set a breakpoint at `Main.java:28` (or an exception breakpoint for `IllegalArgumentException`) to inspect the incoming `marks` value before creating `Student`.
2. In interactive applications, validate user input before constructing `Student` or handle `IllegalArgumentException` with a clear error message.

---

## 6. Corrective Action & Verification
- **Validation Confirmed:** `Student.java:19-21` guards against invalid marks (`< 0` or `> 100`) and prevents corrupt records from entering `StudentService`.
- **Exception Handling Confirmed:** `Main.demonstrateInvalidMarksException()` catches the exception cleanly for demonstration, and `StudentServiceTest.shouldRejectInvalidAndDuplicateStudents()` verifies with `assertThrows(IllegalArgumentException.class, ...)` (`Tests run: 4, Failures: 0, Errors: 0, Skipped: 0`).
