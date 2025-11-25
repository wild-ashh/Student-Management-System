import java.io.Serializable;

/**
 * Student class representing individual student entities
 * Implements Serializable for potential future file storage
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private instance variables (Encapsulation)
    private int id;
    private String name;
    private int age;
    private String course;
    
    /**
     * Constructor to initialize a Student object
     * @param id Student ID (unique identifier)
     * @param name Student name
     * @param age Student age
     * @param course Course enrolled
     */
    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    
    // Getter methods
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getCourse() {
        return course;
    }
    
    // Setter methods
    public void setId(int id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setCourse(String course) {
        this.course = course;
    }
    
    /**
     * Returns formatted string representation of student
     * @return Student details as string
     */
    @Override
    public String toString() {
        return String.format("%-10d %-20s %-10d %-20s", id, name, age, course);
    }
    
    /**
     * Checks equality based on student ID
     * @param obj Object to compare
     * @return true if IDs match
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return id == student.id;
    }
    
    /**
     * Hash code based on student ID
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}