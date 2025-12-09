import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayInfo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Formatter for input and output date format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");

        System.out.print("Enter your birthdate (dd-MM-yy): ");
        String input = scanner.nextLine();

        // Convert user input to LocalDate
        LocalDate birthDate = LocalDate.parse(input, formatter);
        LocalDate today = LocalDate.now();

        // 1. Calculate age
        int age = today.getYear() - birthDate.getYear();

        // If birthday has not happened yet this year, subtract 1
        if (today.isBefore(birthDate.withYear(today.getYear()))) {
            age--;
        }

        // 2. Calculate next birthday
        LocalDate nextBirthday = birthDate.withYear(today.getYear());

        // If next birthday already passed this year, move to next year
        if (!nextBirthday.isAfter(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        long daysUntilNextBirthday = ChronoUnit.DAYS.between(today, nextBirthday);

        // 3. Day of week user was born
        String dayOfWeek = birthDate.getDayOfWeek().toString();

        // Output with proper formatting
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd MMM yyyy");

        System.out.println("\n--- Birthday Information ---");
        System.out.println("You were born on: " + birthDate.format(outputFormat));
        System.out.println("Day of the week: " + dayOfWeek);
        System.out.println("Current age: " + age + " years");
        System.out.println("Next Birthday: " + nextBirthday.format(outputFormat));
        System.out.println("Days until next birthday: " + daysUntilNextBirthday);
    }
}
