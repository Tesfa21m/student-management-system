// Student.java
// This class represents a single student with their personal and academic details.
// It uses encapsulation to protect the data using private fields and public methods.

public class Student {

    // Private fields - encapsulation (OOP concept)
    private int id;
    private String name;
    private int age;
    private String department;
    private double gpa;

    // Constructor - used to create a new Student object
    public Student(int id, String name, int age, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.gpa = gpa;
    }

    // Getter methods - used to read private fields from outside the class

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    // Setter methods - used to update private fields from outside the class

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // This method prints all information about a student in a readable format
    public void displayStudentInfo() {
        System.out.println("--------------------------------------------");
        System.out.println("  Student ID   : " + id);
        System.out.println("  Name         : " + name);
        System.out.println("  Age          : " + age);
        System.out.println("  Department   : " + department);
        System.out.println("  GPA          : " + gpa);
        System.out.println("--------------------------------------------");
    }
}
