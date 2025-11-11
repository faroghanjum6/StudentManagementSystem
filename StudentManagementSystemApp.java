import java.io.*;
import java.util.*;

// Represents a single student
class Student implements Serializable {
    private String name;
    private int rollNumber;
    private String grade;
    private String email;

    public Student(String name, int rollNumber, String grade, String email) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.email = email;
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Roll No: " + rollNumber + " | Name: " + name + 
               " | Grade: " + grade + " | Email: " + email;
    }
}

// Manages all students
class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.dat";

    // Load existing student data
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
            System.out.println("✅ Student data loaded successfully.\n");
        } catch (Exception e) {
            System.out.println("⚠️ No existing data found, starting fresh.\n");
        }
    }

    // Save student data to file
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("❌ Error saving data: " + e.getMessage());
        }
    }

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added successfully.\n");
    }

    public void removeStudent(int rollNumber) {
        Student s = searchStudent(rollNumber);
        if (s != null) {
            students.remove(s);
            System.out.println("✅ Student removed successfully.\n");
        } else {
            System.out.println("❌ Student not found.\n");
        }
    }

    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber)
                return s;
        }
        return null;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students to display.\n");
            return;
        }
        System.out.println("\n---- Student List ----");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    public void editStudent(int rollNumber, Scanner sc) {
        Student s = searchStudent(rollNumber);
        if (s == null) {
            System.out.println("❌ Student not found.\n");
            return;
        }

        System.out.println("Editing student: " + s.getName());
        System.out.print("Enter new name (leave blank to keep same): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("Enter new grade (leave blank to keep same): ");
        String grade = sc.nextLine();
        if (!grade.isEmpty()) s.setGrade(grade);

        System.out.print("Enter new email (leave blank to keep same): ");
        String email = sc.nextLine();
        if (!email.isEmpty()) s.setEmail(email);

        System.out.println("✅ Student information updated successfully.\n");
    }
}

// Console-based User Interface
public class StudentManagementSystemApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.loadFromFile();

        int choice;
        do {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("❌ Invalid input. Enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter roll number: ");
                    int roll = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine().trim();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine().trim();

                    if (name.isEmpty() || grade.isEmpty() || email.isEmpty()) {
                        System.out.println("❌ All fields are required!\n");
                    } else {
                        sms.addStudent(new Student(name, roll, grade, email));
                    }
                }
                case 2 -> {
                    System.out.print("Enter roll number to remove: ");
                    int roll = sc.nextInt();
                    sms.removeStudent(roll);
                }
                case 3 -> {
                    System.out.print("Enter roll number to search: ");
                    int roll = sc.nextInt();
                    Student s = sms.searchStudent(roll);
                    if (s != null) System.out.println("✅ Found: " + s + "\n");
                    else System.out.println("❌ Student not found.\n");
                }
                case 4 -> {
                    System.out.print("Enter roll number to edit: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    sms.editStudent(roll, sc);
                }
                case 5 -> sms.displayAllStudents();
                case 6 -> {
                    System.out.println("💾 Saving data and exiting...");
                    sms.saveToFile();
                    System.out.println("👋 Goodbye!");
                }
                default -> System.out.println("❌ Invalid choice.\n");
            }
        } while (choice != 6);
        sc.close();
    }
}
