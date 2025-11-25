import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main class - Entry point for Student Management System
 * Provides menu-driven console interface for CRUD operations
 * Menu Options: 1. Add Student, 2. Update Student, 3. Delete Student
 *               4. Search Student, 5. List All Students, 6. Exit
 */
public class Main {
    private static StudentManagementSystem sms = new StudentManagementSystem();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║   🎓 STUDENT MANAGEMENT SYSTEM 🎓                ║");
        System.out.println("║   Object-Oriented Console Application            ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getValidChoice();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    listAllStudents();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n✅ Thank you for using Student Management System!");
                    System.out.println("👋 Goodbye!\n");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu with numbered options
     */
    private static void displayMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("           STUDENT MANAGEMENT SYSTEM");
        System.out.println("═".repeat(50));
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. Search Student");
        System.out.println("5. List All Students");
        System.out.println("6. Exit");
        System.out.println("═".repeat(50));
        System.out.print("Enter your choice (1-6): ");
    }
    
    /**
     * Gets valid integer choice from user
     * @return Valid choice number
     */
    private static int getValidChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Invalid input. Please enter a number (1-6): ");
            scanner.next();
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return choice;
    }
    
    /**
     * Adds a new student to the system
     */
    private static void addStudent() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("           ➕ ADD NEW STUDENT");
        System.out.println("─".repeat(50));
        
        // Get and validate ID
        int id = getValidId();
        
        // Get name
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("❌ Name cannot be empty. Enter name: ");
            name = scanner.nextLine().trim();
        }
        
        // Get and validate age
        int age = getValidAge();
        
        // Get course
        System.out.print("Enter course: ");
        String course = scanner.nextLine().trim();
        while (course.isEmpty()) {
            System.out.print("❌ Course cannot be empty. Enter course: ");
            course = scanner.nextLine().trim();
        }
        
        // Create and add student
        Student student = new Student(id, name, age, course);
        if (sms.addStudent(student)) {
            System.out.println("\n✅ Student added successfully!");
            sms.displayStudent(student);
        } else {
            System.out.println("\n❌ Error: Student with ID " + id + " already exists.");
        }
    }
    
    /**
     * Updates an existing student's details
     */
    private static void updateStudent() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("           ✏️  UPDATE STUDENT DETAILS");
        System.out.println("─".repeat(50));
        
        System.out.print("Enter student ID to update: ");
        int id = getValidId();
        
        Optional<Student> studentOpt = sms.findStudentById(id);
        if (!studentOpt.isPresent()) {
            System.out.println("\n❌ Student with ID " + id + " not found.");
            return;
        }
        
        Student student = studentOpt.get();
        System.out.println("\n📋 Current details:");
        sms.displayStudent(student);
        
        System.out.println("\n💡 Press Enter to keep current value");
        
        // Update name
        System.out.print("Enter new name [" + student.getName() + "]: ");
        String name = scanner.nextLine().trim();
        
        // Update age
        System.out.print("Enter new age [" + student.getAge() + "]: ");
        String ageInput = scanner.nextLine().trim();
        int age = 0;
        if (!ageInput.isEmpty()) {
            try {
                age = Integer.parseInt(ageInput);
                if (age < 1 || age > 150) {
                    System.out.println("⚠️  Invalid age. Keeping current value.");
                    age = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Invalid age. Keeping current value.");
            }
        }
        
        // Update course
        System.out.print("Enter new course [" + student.getCourse() + "]: ");
        String course = scanner.nextLine().trim();
        
        if (sms.updateStudent(id, name, age, course)) {
            System.out.println("\n✅ Student updated successfully!");
            sms.displayStudent(sms.findStudentById(id).get());
        } else {
            System.out.println("\n❌ Error updating student.");
        }
    }
    
    /**
     * Deletes a student from the system
     */
    private static void deleteStudent() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("           🗑️  DELETE STUDENT");
        System.out.println("─".repeat(50));
        
        System.out.print("Enter student ID to delete: ");
        int id = getValidId();
        
        Optional<Student> studentOpt = sms.findStudentById(id);
        if (!studentOpt.isPresent()) {
            System.out.println("\n❌ Student with ID " + id + " not found.");
            return;
        }
        
        Student student = studentOpt.get();
        sms.displayStudent(student);
        
        System.out.print("\n⚠️  Are you sure you want to delete this student? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes") || confirmation.equals("y")) {
            if (sms.deleteStudent(id)) {
                System.out.println("\n✅ Student deleted successfully.");
            } else {
                System.out.println("\n❌ Error deleting student.");
            }
        } else {
            System.out.println("\n↩️  Deletion cancelled.");
        }
    }
    
    /**
     * Searches for students by ID or name
     */
    private static void searchStudent() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("           🔍 SEARCH STUDENT");
        System.out.println("─".repeat(50));
        System.out.println("  1. Search by ID");
        System.out.println("  2. Search by Name");
        System.out.println("─".repeat(50));
        System.out.print("Enter choice (1-2): ");
        
        int choice = getValidChoice();
        
        if (choice == 1) {
            System.out.print("Enter student ID: ");
            int id = getValidId();
            Optional<Student> studentOpt = sms.findStudentById(id);
            
            if (studentOpt.isPresent()) {
                sms.displayStudent(studentOpt.get());
            } else {
                System.out.println("\n❌ Student with ID " + id + " not found.");
            }
        } else if (choice == 2) {
            System.out.print("Enter student name (or part of name): ");
            String name = scanner.nextLine().trim();
            
            ArrayList<Student> results = sms.searchStudentsByName(name);
            
            if (results.isEmpty()) {
                System.out.println("\n❌ No students found with name containing: " + name);
            } else {
                System.out.println("\n✅ Found " + results.size() + " student(s):");
                System.out.println("\n" + "═".repeat(75));
                System.out.printf("%-10s %-20s %-10s %-20s%n", "ID", "NAME", "AGE", "COURSE");
                System.out.println("─".repeat(75));
                for (Student student : results) {
                    System.out.println(student);
                }
                System.out.println("═".repeat(75));
            }
        } else {
            System.out.println("\n❌ Invalid choice.");
        }
    }
    
    /**
     * Lists all students in the system in tabular format
     */
    private static void listAllStudents() {
        sms.displayAllStudents();
    }
    
    /**
     * Gets and validates student ID
     * @return Valid student ID
     */
    private static int getValidId() {
        int id = 0;
        boolean valid = false;
        
        while (!valid) {
            System.out.print("Enter student ID (positive number): ");
            if (scanner.hasNextInt()) {
                id = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (id > 0) {
                    valid = true;
                } else {
                    System.out.println("❌ ID must be a positive number.");
                }
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
        
        return id;
    }
    
    /**
     * Gets and validates student age
     * @return Valid student age
     */
    private static int getValidAge() {
        int age = 0;
        boolean valid = false;
        
        while (!valid) {
            System.out.print("Enter student age (1-150): ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (age >= 1 && age <= 150) {
                    valid = true;
                } else {
                    System.out.println("❌ Age must be between 1 and 150.");
                }
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
        
        return age;
    }
}