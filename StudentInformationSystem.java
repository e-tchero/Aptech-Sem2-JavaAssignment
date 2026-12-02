import java.time.LocalDate; // Provides date handling and date validation.
import java.time.format.DateTimeParseException; // Allows the program to catch an incorrectly formatted date.
import java.util.ArrayList; // Imports ArrayList, which can grow as students are added.
import java.util.Scanner; // Imports Scanner to receive input typed by the user.

public class StudentInformationSystem { // Main class that controls the student information system.
    // Creates an ArrayList that stores Student objects; it starts empty.
    private ArrayList<Student> students = new ArrayList<>();

    // Method for collecting a student's details and adding a Student object to the list.
    public void addStudent(Scanner input) {
        System.out.println("\nEnter the student's information:");

        // nextLine() reads the text entered by the user.
        System.out.print("Student ID: ");
        String studentId = input.nextLine();

        System.out.print("First name: ");
        String firstName = input.nextLine();

        System.out.print("Last name: ");
        String lastName = input.nextLine();

        System.out.print("Date of birth (YYYY-MM-DD): ");
        LocalDate dateOfBirth; // Declares a variable to hold the parsed date.
        try {
            dateOfBirth = LocalDate.parse(input.nextLine()); // Converts the entered text into a LocalDate.
            if (dateOfBirth.isAfter(LocalDate.now())) { // Checks that the date is not later than today.
                System.out.println("Date of birth cannot be in the future. Student was not added.");
                return; // Stops this method so an invalid student is not added.
            }
        } catch (DateTimeParseException e) { // Runs if the date is not in the expected format or is invalid.
            System.out.println("Invalid date format. Student was not added.");
            return; // Stops this method because the date could not be read.
        }

        System.out.print("Gender: ");
        String gender = input.nextLine();

        System.out.print("Email address: ");
        String email = input.nextLine();

        System.out.print("Phone number: ");
        String phoneNumber = input.nextLine();

        System.out.print("Course/Department: ");
        String course = input.nextLine();

        System.out.print("Level: ");
        String level = input.nextLine();

        // 'new Student(...)' calls the Student constructor and creates a Student object.
        Student student = new Student(studentId, firstName, lastName,
                dateOfBirth, gender, email, phoneNumber, course, level);

        students.add(student); // Stores the new Student object inside the ArrayList.
        System.out.println("Student record added successfully.");
    }

    // Method for displaying every student currently stored in the ArrayList.
    public void displayAllStudents() {
        if (students.isEmpty()) { // Checks whether the list contains zero students.
            System.out.println("\nNo student records have been added yet.");
            return; // Ends this method because there is nothing to display.
        }

        System.out.println("\nTotal students: " + students.size()); // size() returns the number of stored students.
        for (Student student : students) { // Enhanced for loop visits each Student object in the list.
            student.displayDetails(); // Calls the Student class method to print that student's information.
        }
    }

    // The main() method is where Java starts running this application.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Creates a Scanner to read keyboard input.
        StudentInformationSystem system = new StudentInformationSystem(); // Creates the system object.
        boolean running = true; // Controls whether the menu should continue appearing.

        while (running) { // Repeats the menu while running remains true.
            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add student");
            System.out.println("2. Display all students");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine(); // Reads the user's menu choice as text.

            switch (choice) { // Selects an action based on the user's choice.
                case "1":
                    system.addStudent(input); // Calls the method that collects and stores a student.
                    break; // Exits this switch case.
                case "2":
                    system.displayAllStudents(); // Calls the method that displays all stored students.
                    break;
                case "3":
                    running = false; // Makes the while loop stop after this menu cycle.
                    System.out.println("Exiting Student Information System.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3."); // Handles any other input.
            }
        }

        input.close(); // Closes the Scanner when the application is finished.
    }
}
