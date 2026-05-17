// Main.java
// This is the entry point of the Student Management System.
// It handles the menu display and user interaction using Scanner.
// The program runs in a loop until the user decides to exit.

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create a StudentManager object to handle all student operations
        StudentManager manager = new StudentManager();

        // Scanner is used to read input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Load a few sample students so the system is not empty on startup
        loadSampleData(manager);

        int choice = 0;

        // Keep showing the menu until the user chooses to exit (option 7)
        while (choice != 7) {

            printMenu();

            System.out.print("  Enter your choice: ");

            // Basic check to make sure the user entered a number
            if (!scanner.hasNextInt()) {
                System.out.println("\n  [!] Invalid input. Please enter a number between 1 and 7.");
                scanner.next(); // clear the invalid input
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume the leftover newline character

            System.out.println(); // blank line for readability

            switch (choice) {

                case 1:
                    // ---- ADD STUDENT ----
                    System.out.println("  === Add New Student ===");
                    System.out.print("  Enter Student ID   : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Enter Name         : ");
                    String name = scanner.nextLine();

                    System.out.print("  Enter Age          : ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Enter Department   : ");
                    String dept = scanner.nextLine();

                    System.out.print("  Enter GPA (0.0-4.0): ");
                    double gpa = scanner.nextDouble();
                    scanner.nextLine();

                    manager.addStudent(id, name, age, dept, gpa);
                    break;

                case 2:
                    // ---- VIEW ALL STUDENTS ----
                    manager.displayAllStudents();
                    break;

                case 3:
                    // ---- SEARCH STUDENT ----
                    System.out.print("  Enter Student ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();
                    manager.searchStudent(searchId);
                    break;

                case 4:
                    // ---- UPDATE STUDENT ----
                    System.out.println("  === Update Student ===");
                    System.out.print("  Enter Student ID to update : ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Enter new Name             : ");
                    String newName = scanner.nextLine();

                    System.out.print("  Enter new Age              : ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Enter new Department       : ");
                    String newDept = scanner.nextLine();

                    System.out.print("  Enter new GPA (0.0-4.0)    : ");
                    double newGpa = scanner.nextDouble();
                    scanner.nextLine();

                    manager.updateStudent(updateId, newName, newAge, newDept, newGpa);
                    break;

                case 5:
                    // ---- DELETE STUDENT ----
                    System.out.print("  Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Are you sure you want to delete this student? (yes/no): ");
                    String confirm = scanner.nextLine();

                    if (confirm.equalsIgnoreCase("yes")) {
                        manager.deleteStudent(deleteId);
                    } else {
                        System.out.println("\n  [i] Delete operation cancelled.");
                    }
                    break;

                case 6:
                    // ---- SHOW TOTAL COUNT ----
                    manager.showTotalStudents();
                    break;

                case 7:
                    // ---- EXIT ----
                    System.out.println("  Thank you for using the Student Management System.");
                    System.out.println("  Goodbye!\n");
                    break;

                default:
                    System.out.println("  [!] Invalid choice. Please enter a number from 1 to 7.");
            }

            System.out.println(); // spacing after each operation
        }

        scanner.close(); // good practice: close the scanner when done
    }

    // -------------------------------------------------------
    // Helper method to print the main menu
    // -------------------------------------------------------
    static void printMenu() {
        System.out.println("  ==========================================");
        System.out.println("      STUDENT MANAGEMENT SYSTEM - JIT");
        System.out.println("  ==========================================");
        System.out.println("   1. Add New Student");
        System.out.println("   2. View All Students");
        System.out.println("   3. Search Student by ID");
        System.out.println("   4. Update Student Information");
        System.out.println("   5. Delete Student");
        System.out.println("   6. Show Total Number of Students");
        System.out.println("   7. Exit");
        System.out.println("  ==========================================");
    }

    // -------------------------------------------------------
    // Helper method to pre-load some sample student data
    // This helps during testing so we don't start with empty list
    // -------------------------------------------------------
    static void loadSampleData(StudentManager manager) {
        manager.addStudent(1001, "Abebe Girma", 20, "Computer Science", 3.75);
        manager.addStudent(1002, "Chaltu Bekele", 21, "Information Technology", 3.40);
        manager.addStudent(1003, "Dawit Tesfaye", 22, "Software Engineering", 2.90);
        System.out.println("\n  [i] Sample student data loaded.\n");
    }
}
