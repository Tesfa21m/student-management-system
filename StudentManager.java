// StudentManager.java
// This class manages a list of students.
// It handles adding, viewing, updating, and deleting students.
// This is the "logic layer" of the system.

import java.util.ArrayList;

public class StudentManager {

    // ArrayList to store all student objects
    // I used ArrayList instead of an array because it can grow dynamically
    private ArrayList<Student> studentList;

    // Constructor - initializes the empty list when the manager starts
    public StudentManager() {
        studentList = new ArrayList<>();
    }

    // -------------------------------------------------------
    // Method 1: Add a new student to the list
    // -------------------------------------------------------
    public void addStudent(int id, String name, int age, String department, double gpa) {

        // First, check if a student with this ID already exists
        if (findStudentById(id) != null) {
            System.out.println("\n  [!] Error: A student with ID " + id + " already exists.");
            return;
        }

        // Basic validation for GPA range
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("\n  [!] Error: GPA must be between 0.0 and 4.0.");
            return;
        }

        // Create a new Student object and add it to the list
        Student newStudent = new Student(id, name, age, department, gpa);
        studentList.add(newStudent);
        System.out.println("\n  [+] Student \"" + name + "\" added successfully!");
    }

    // -------------------------------------------------------
    // Method 2: Display all students currently in the system
    // -------------------------------------------------------
    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("\n  [!] No students found. The list is empty.");
            return;
        }

        System.out.println("\n  ============ ALL STUDENTS (" + studentList.size() + " total) ============");
        for (Student s : studentList) {
            s.displayStudentInfo();
        }
    }

    // -------------------------------------------------------
    // Method 3: Search for one specific student by ID
    // -------------------------------------------------------
    public void searchStudent(int id) {
        Student found = findStudentById(id);

        if (found != null) {
            System.out.println("\n  [*] Student Found:");
            found.displayStudentInfo();
        } else {
            System.out.println("\n  [!] No student found with ID: " + id);
        }
    }

    // -------------------------------------------------------
    // Method 4: Update a student's information
    // -------------------------------------------------------
    public void updateStudent(int id, String newName, int newAge, String newDept, double newGpa) {
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("\n  [!] Cannot update. No student found with ID: " + id);
            return;
        }

        if (newGpa < 0.0 || newGpa > 4.0) {
            System.out.println("\n  [!] Error: GPA must be between 0.0 and 4.0.");
            return;
        }

        // Use setter methods to update the student object
        student.setName(newName);
        student.setAge(newAge);
        student.setDepartment(newDept);
        student.setGpa(newGpa);

        System.out.println("\n  [~] Student ID " + id + " updated successfully!");
        student.displayStudentInfo();
    }

    // -------------------------------------------------------
    // Method 5: Delete a student by their ID
    // -------------------------------------------------------
    public void deleteStudent(int id) {
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("\n  [!] Cannot delete. No student found with ID: " + id);
            return;
        }

        studentList.remove(student);
        System.out.println("\n  [-] Student with ID " + id + " has been deleted.");
    }

    // -------------------------------------------------------
    // Method 6: Count how many students are in the system
    // -------------------------------------------------------
    public void showTotalStudents() {
        System.out.println("\n  [i] Total number of students: " + studentList.size());
    }

    // -------------------------------------------------------
    // Private helper method: find a Student object by ID
    // This is used internally by other methods in this class
    // -------------------------------------------------------
    private Student findStudentById(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;  // return the matching student
            }
        }
        return null;  // return null if not found
    }
}
