package student;

import java.util.ArrayList;

/**
 * Provides sample student records stored in an ArrayList for analytics demonstrations.
 */
public final class StudentData {

    private StudentData() {
        // Utility class; prevent instantiation.
    }

    /**
     * Returns an ArrayList of 12 realistic students covering all grade ranges (A-F)
     * and both pass (>= 50) and fail (< 50) cases.
     *
     * @return mutable ArrayList of sample Student objects
     */
    public static ArrayList<Student> getSampleStudents() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Aarav Sharma", 94));
        students.add(new Student(102, "Diya Nair", 86));
        students.add(new Student(103, "Rohan Verma", 73));
        students.add(new Student(104, "Sneha Iyer", 64));
        students.add(new Student(105, "Karthik Reddy", 55));
        students.add(new Student(106, "Meera Joshi", 42));
        students.add(new Student(107, "Vikram Patel", 91));
        students.add(new Student(108, "Ananya Das", 35));
        students.add(new Student(109, "Siddharth Rao", 50));
        students.add(new Student(110, "Pooja Menon", 78));
        students.add(new Student(111, "Arjun Kulkarni", 49));
        students.add(new Student(112, "Neha Gupta", 82));
        return students;
    }
}
