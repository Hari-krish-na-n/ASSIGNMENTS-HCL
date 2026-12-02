# One-Page Explanation — Student Analytics Application (Java 17)

This project demonstrates **Functional Interfaces**, **Stream API**, **`Optional`**, **Text Blocks**, and **Switch Expressions** on an `ArrayList<Student>` of 12 student records.

---

## 1. Functional Interfaces (`java.util.function`)

- **`Predicate<Student>` (Condition Check):** Takes a `Student` and returns `true` or `false`. In `StudentService`, `student -> student.getMarks() >= 50` checks whether a student passed. Passed to `stream.filter(...)`, it keeps only passing students (`9` out of `12`).
- **`Function<Student, String>` (Data Transformation):** Takes a `Student` and converts it into another type—here a formatted `String` (`ID: 101 | Name: Aarav Sharma | Marks: 94`). Passed to `stream.map(...)`, it transforms each filtered student object into printable text.
- **`Consumer<String>` (Action Without Return Value):** Takes a `String` and performs an action (`System.out::println`) without returning anything. Passed to `stream.forEach(...)`, it prints every converted student line.

---

## 2. How Stream Pipelines Work

A **Stream** processes data in a clean **Source → Intermediate Operations → Terminal Operation** pipeline without modifying the original `ArrayList`:

1. `students.stream()` creates the stream from the collection.
2. Intermediate operations (`filter()`, `map()`, `mapToInt()`) transform or narrow elements lazily.
3. A terminal operation (`forEach()`, `count()`, `max()`, `average()`, `findFirst()`) executes the pipeline and produces the final result.

---

## 3. Stream Operations Used (`filter`, `count`, `max`, `average`)

- **`filter()` + `count()`:** Filters students with `marks >= 50` and counts how many passed (`9`).
- **`mapToInt()` + `max()`:** Extracts primitive `int` marks (`Student::getMarks`) into an `IntStream` and finds the highest score (`OptionalInt` → `94`).
- **`mapToInt()` + `average()`:** Computes the arithmetic mean of all marks (`OptionalDouble` → `66.58`).
- **Empty-List Safety:** Guard checks return `0` or `OptionalInt.empty()` / `OptionalDouble.empty()`, and the caller supplies safe defaults with `.orElse(0)` / `.orElse(0.0)`.

---

## 4. Safe Lookup with `Optional<Student>`

`findStudentById(students, id)` uses `filter(...)` followed by `findFirst()`, returning `Optional<Student>` instead of `null`. This avoids `NullPointerException` and unsafe `.get()` calls:

- **`ifPresentOrElse()`:** Prints the found student when present (`ID 104`), or prints a clear "not found" message when absent (`ID 999`).
- **`orElse()`:** Supplies a fallback value (`"Unknown Student"`) when the `Optional` is empty.

---

## 5. Text Blocks (`"""`) and Switch Expressions

- **Text Blocks (`""" ... """`):** Used in `generateReport()` to write a readable multi-line report template with aligned headers, summary metrics, and student rows filled via `.formatted(...)`, avoiding messy `\n` concatenation.
- **Switch Expressions:** `GradeCalculator.calculateGrade(int marks)` first validates that marks are between `0` and `100` (throwing `IllegalArgumentException` otherwise), then divides `marks / 10` and uses a Java 17 arrow `switch` expression (`case 10, 9 -> "A"`, `case 8 -> "B"`, `case 7 -> "C"`, `case 6 -> "D"`, `case 5 -> "E"`, `default -> "F"`) to return the letter grade concisely without `break` statements.
