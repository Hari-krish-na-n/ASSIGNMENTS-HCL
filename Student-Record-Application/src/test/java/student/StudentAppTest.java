package student;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentAppTest {

    @Test
    void shouldAddDisplayAndSearchStudentById() {
        StudentApp app = new StudentApp();
        Student s1 = new Student(101, "Aarav Sharma", 88);
        Student s2 = new Student(102, "Diya Nair", 92);

        assertTrue(app.addStudent(s1));
        assertTrue(app.addStudent(s2));
        assertFalse(app.addStudent(new Student(101, "Duplicate", 70)));

        assertEquals(2, app.getAllStudents().size());

        Optional<Student> found = app.findStudentById(102);
        assertTrue(found.isPresent());
        assertEquals("Diya Nair", found.orElseThrow().getName());
        assertTrue(app.findStudentById(999).isEmpty());
    }
}
