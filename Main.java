import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your date of birth (YYYY-MM-DD): ");
        String dob = input.nextLine();

        try {
            LocalDate dateOfBirth = LocalDate.parse(dob);

            // Instantiate the AgeCalculator class.
            AgeCalculator calculator = new AgeCalculator();

            // Use the object to call the age-calculation method.
            int age = calculator.calculateAge(dateOfBirth);

            System.out.println("Your age is: " + age + " years.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use YYYY-MM-DD (for example, 2009-05-15).");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }
    }
}
