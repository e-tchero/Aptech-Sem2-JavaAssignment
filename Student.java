import java.time.LocalDate; // Imports LocalDate so the class can store a student's date of birth.

public class Student { // Defines the Student class; each object represents one student.
    // These private variables store the information belonging to one student.
    private String studentId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String email;
    private String phoneNumber;
    private String course;
    private String level;

    // Constructor: runs when a new Student object is created and receives all its details.
    public Student(String studentId, String firstName, String lastName,
                   LocalDate dateOfBirth, String gender, String email,
                   String phoneNumber, String course, String level) {
        // 'this' refers to the current object; it assigns each received value to its field.
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.level = level;
    }

    // Method 1: combines the first and last names and returns the result.
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Method 2: prints all the details stored in this Student object.
    public void displayDetails() {
        System.out.println("\n----- STUDENT INFORMATION -----");
        System.out.println("Student ID: " + studentId);
        System.out.println("Full Name: " + getFullName()); // Reuses the getFullName() method.
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Course: " + course);
        System.out.println("Level: " + level);
        System.out.println("--------------------------------");
    }
}
