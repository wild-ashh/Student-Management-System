import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * StudentManagementSystem class handles all CRUD operations
 * Manages a collection of Student objects using ArrayList
 * Provides methods for Add, Update, Delete, Search, and List operations
 */
public class StudentManagementSystem {
    // ArrayList to store student objects
    private ArrayList<Student> students;
    
    /**
     * Constructor initializes the student ArrayList
     */
    public StudentManagementSystem() {
        this.students = new ArrayList<>();
    }
    
    /**
     * Adds a new student to the system
     * @param student Student object to add
     * @return true if added successfully, false if ID already exists
     */
    public boolean addStudent(Student student) {
        // Check if student with same ID already exists
        if (findStudentById(student.getId()).isPresent()) {
            return false;
        }
        students.add(student);
        return true;
    }
    
    /**
     * Updates an existing student's details
     * @param id Student ID to update
     * @param name New name (null to keep existing)
     * @param age New age (0 to keep existing)
     * @param course New course (null to keep existing)
     * @return true if updated successfully
     */
    public boolean updateStudent(int id, String name, int age, String course) {
        Optional<Student> studentOpt = findStudentById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            if (name != null && !name.trim().isEmpty()) {
                student.setName(name);
            }
            if (age > 0) {
                student.setAge(age);
            }
            if (course != null && !course.trim().isEmpty()) {
                student.setCourse(course);
            }
            return true;
        }
        return false;
    }
    
    /**
     * Deletes a student by ID
     * @param id Student ID to delete
     * @return true if deleted successfully
     */
    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
    
    /**
     * Finds a student by ID
     * @param id Student ID to search
     * @return Optional containing student if found
     */
    public Optional<Student> findStudentById(int id) {
        return students.stream()
                      .filter(s -> s.getId() == id)
                      .findFirst();
    }
    
    /**
     * Searches students by name (case-insensitive partial match)
     * @param name Name to search
     * @return ArrayList of matching students
     */
    public ArrayList<Student> searchStudentsByName(String name) {
        ArrayList<Student> results = new ArrayList<>();
        String searchTerm = name.toLowerCase();
        
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(searchTerm)) {
                results.add(student);
            }
        }
        
        return results;
    }
    
    /**
     * Gets all students
     * @return ArrayList of all students
     */
    public ArrayList<Student> getAllStudents() {
        return students;
    }
    
    /**
     * Checks if system has any students
     * @return true if no students exist
     */
    public boolean isEmpty() {
        return students.isEmpty();
    }
    
    /**
     * Gets total number of students
     * @return Count of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Displays all students in a formatted table
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\n❌ No students found in the system.");
            return;
        }
        
        System.out.println("\n" + "═".repeat(75));
        System.out.println("                      📚 STUDENT LIST");
        System.out.println("═".repeat(75));
        System.out.printf("%-10s %-20s %-10s %-20s%n", "ID", "NAME", "AGE", "COURSE");
        System.out.println("─".repeat(75));
        
        for (Student student : students) {
            System.out.println(student);
        }
        
        System.out.println("═".repeat(75));
        System.out.println("Total Students: " + students.size());
        System.out.println("═".repeat(75));
    }
    
    /**
     * Displays a single student's details
     * @param student Student to display
     */
    public void displayStudent(Student student) {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("           📋 STUDENT DETAILS");
        System.out.println("═".repeat(50));
        System.out.println("ID:     " + student.getId());
        System.out.println("Name:   " + student.getName());
        System.out.println("Age:    " + student.getAge());
        System.out.println("Course: " + student.getCourse());
        System.out.println("═".repeat(50));
    }
}