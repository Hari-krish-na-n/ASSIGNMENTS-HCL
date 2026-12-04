# Debugging Report — Logical Defect in Average Marks Calculation

## 1. Bug Description
`StudentService.calculateAverageMarks()` sums all student marks and divides by the number of students. In the initial version, both `totalMarks` (`int`) and `students.size()` (`int`) were integers, causing Java to perform **integer division** (`totalMarks / students.size()`) before widening the result to `double`.

## 2. Expected Behavior
For three students with marks `85`, `90`, and `78`:
- `totalMarks` = `253`
- `students.size()` = `3`
- Expected average: `253 / 3.0 = 84.333...` (`84.33` formatted to two decimal places).

## 3. Actual Incorrect Behavior (Observed Before Fix)
Running the defective code produced:
```text
Average Marks: 84.00
```
Running `mvn test` before the fix produced:
```text
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0
[ERROR]   StudentServiceTest.shouldCalculateExactAverageMarksWithDecimals:55 expected: <84.33> but was: <84.0>
```

## 4. Breakpoint Location & IDE Debugging Instructions
*(Note: The build and tests were executed via Maven CLI; the steps below give the exact reproducible IDE debugger procedure for IntelliJ IDEA or VS Code.)*

- **File:** `src/main/java/com/hcl/assignment4/StudentService.java`
- **Exact Breakpoint Line:** Line `48` (the `return ...` line inside `calculateAverageMarks()`), or Line `44` to watch `totalMarks` accumulate across the loop.

### How to Debug in IntelliJ IDEA / VS Code
1. Open `StudentService.java` and click the left gutter next to **Line 44** (or **Line 48**) to place a red breakpoint dot.
2. Open `Main.java` (or `StudentServiceTest.java`) and click **Debug 'Main.main()'** (IntelliJ) / **Debug Java** (VS Code).
3. When execution pauses at the breakpoint:
   - **Step Over (`F8` / `F10`):** Moves to the next line in `calculateAverageMarks()` without entering `student.getMarks()`.
   - **Step Into (`F7` / `F11`):** Steps inside `student.getMarks()` if you want to inspect the getter call.
   - **Resume (`F9` / `F5`):** Continues execution to the next breakpoint hit or program end.
4. **Variables to Inspect in the Variables Pane:**
   - `students.size()` → `3`
   - `totalMarks` after the loop → `253`
   - Expression evaluation: `totalMarks / students.size()` evaluates to integer `84` instead of `84.3333...`.

## 5. Root Cause
In Java, dividing an `int` by an `int` discards the fractional remainder (`253 / 3 == 84`), even when the method return type is `double`.

## 6. Correction Made
Updated `StudentService.java` line `48` to cast `totalMarks` to `double` before dividing:
```java
return (double) totalMarks / students.size();
```

## 7. Corrected Output (Observed After Fix)
```text
Average Marks: 84.33
```
```text
[INFO] Running com.hcl.assignment4.StudentServiceTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## 8. Lessons Learned
- Always check operand types in arithmetic expressions—integer division silently truncates decimals without throwing an exception.
- Writing a unit test with non-divisible numbers (`253 / 3`) catches precision defects immediately.
