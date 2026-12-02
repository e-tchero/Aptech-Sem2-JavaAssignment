# Mini Student Information System

## 1. Project overview

The Mini Student Information System is a console-based Java application that collects student information from an end user, creates a Student object for each record, and stores the objects in an `ArrayList<Student>`.

The application uses object-oriented programming (OOP). The work is separated into two classes so that student data and student-management operations are not placed in one class.

## 2. Objectives

- Accept student information from the end user.
- Represent each student as an object.
- Store multiple Student objects in an ArrayList.
- Display all student records currently stored.
- Demonstrate class creation, object instantiation, constructors, methods, and collection handling.

## 3. Technologies and requirements

- Programming language: Java
- IDE: IntelliJ IDEA
- Java version: Java 25 (the project also uses standard Java APIs available in modern Java versions)
- Libraries: Java standard library only
- Input: Console using `java.util.Scanner`
- Date handling: `java.time.LocalDate`
- Data collection: `java.util.ArrayList`

## 4. Project structure

```text
Aptech-Sem2-JavaAssignment/
├── Main.java
├── AgeCalculator.java
├── Student.java
├── StudentInformationSystem.java
└── README.md
```

The first two Java files belong to the separate date-of-birth age-calculator exercise. The Mini Student Information System uses `Student.java` and `StudentInformationSystem.java`.

## 5. Student information collected

The `Student` class stores the following nine properties:

| Property | Description |
|---|---|
| studentId | Unique student identification/reference |
| firstName | Student's first name |
| lastName | Student's surname |
| dateOfBirth | Student's date of birth |
| gender | Student's gender |
| email | Student's email address |
| phoneNumber | Student's contact number |
| course | Student's course or department |
| level | Student's current academic level |

## 6. Class descriptions

### 6.1 Student.java

This class is the model for an individual student. It contains the nine student properties and a constructor that receives and assigns their values.

Methods:

- `getFullName()`: joins the first name and last name and returns the full name.
- `displayDetails()`: prints the student's information to the console. It calls `getFullName()` to display the full name.

### 6.2 StudentInformationSystem.java

This class manages the student records and contains the application's `main()` method.

Main data structure:

```java
private ArrayList<Student> students = new ArrayList<>();
```

Methods:

- `addStudent(Scanner input)`: collects the student's details, validates the date of birth, creates a Student object, and adds that object to the ArrayList.
- `displayAllStudents()`: checks whether the list is empty. If it is not empty, it loops through the list and displays each student's details.
- `main(String[] args)`: displays the menu, reads the user's choice, and calls the appropriate operation.

## 7. Object instantiation and ArrayList storage

The system creates a Student object using the Student class constructor:

```java
Student student = new Student(
    studentId, firstName, lastName, dateOfBirth,
    gender, email, phoneNumber, course, level
);
```

The object is then stored in the ArrayList:

```java
students.add(student);
```

This allows the list to hold multiple Student objects. The system uses a for-each loop to retrieve and display the objects.

## 8. How to run the application in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Open the `Aptech-Sem2-JavaAssignment` project folder.
3. In the Project panel, locate `StudentInformationSystem.java`.
4. Open the file.
5. Click the green Run icon beside the `main()` method, or right-click the file and select **Run 'StudentInformationSystem.main()'**.
6. Use the console menu to operate the application.

Alternatively, from a terminal opened in the project directory, compile and run:

```bash
javac Student.java StudentInformationSystem.java
java StudentInformationSystem
```

## 9. Using the menu

The application displays three options:

1. **Add student** — enter the requested student information. The application creates a Student object and stores it in the ArrayList.
2. **Display all students** — displays every student record currently held in the list, together with the total number of students.
3. **Exit** — ends the application.

For the date of birth, use the format `YYYY-MM-DD`, for example `2005-04-12`. Dates that cannot be parsed or are in the future are rejected, and that student record is not added.

## 10. Sample test

Example input:

```text
Menu choice: 1
Student ID: STU001
First name: John
Last name: Doe
Date of birth: 2005-04-12
Gender: Male
Email address: john.doe@example.com
Phone number: 08012345678
Course/Department: Software Engineering
Level: Level 2
```

Expected result after choosing **Display all students**:

```text
Total students: 1

----- STUDENT INFORMATION -----
Student ID: STU001
Full Name: John Doe
Date of Birth: 2005-04-12
Gender: Male
Email: john.doe@example.com
Phone Number: 08012345678
Course: Software Engineering
Level: Level 2
--------------------------------
```

## 11. Validation and limitations

- An invalid date format is rejected.
- A date of birth later than the current date is rejected.
- The application reports when no student records have been added.
- An invalid menu option is handled with an error message.
- Records are stored in memory in an ArrayList. They are not saved to a file or database, so records are lost when the application exits.

## 12. Conclusion

The Mini Student Information System demonstrates how Java classes can be separated by responsibility, how objects are instantiated from a class, and how an ArrayList can store and manage multiple objects. It accepts end-user input and provides operations to add and display student records.
