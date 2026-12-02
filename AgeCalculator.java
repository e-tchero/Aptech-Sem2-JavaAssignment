import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {

    public int calculateAge(LocalDate dateOfBirth) {
        LocalDate today = LocalDate.now();

        if (dateOfBirth.isAfter(today)) {
            throw new IllegalArgumentException("Date of birth cannot be in the future.");
        }

        return Period.between(dateOfBirth, today).getYears();
    }
}
