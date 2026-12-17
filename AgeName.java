/**
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    AgeName — do-while Input Validation
 * Due Date:      12/11/26
 */

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AgeName {
    public static void main(String[] args) {
        // run stamp shows when the program was run
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + LocalDateTime.now().format(stamp));

        Scanner input = new Scanner(System.in);
        String name;
        int age;

        // re-prompt until the trimmed name is at least 4 characters
        do {
            System.out.println("What is your first name?");
            name = input.nextLine().trim();
            if (name.length() < 4) {
                System.out.println("Your name needs to be at least 4 characters long.");
            }
        } while (name.length() < 4);

        // re-prompt until the age is between 18 and 65, inclusive
        do {
            System.out.println("\nWhat is your current age?");
            age = input.nextInt();
            if (age < 18 || age > 65) {
                System.out.println("Age must be between 18 and 65.");
            }
        } while (age < 18 || age > 65);

        System.out.println("\n" + name + " is " + age + " years old.");

        // birth year depends on whether the birthday has happened yet this year
        int currentYear = LocalDate.now().getYear();
        int birthdayPassed = currentYear - age;
        int birthdayNotYet = currentYear - age - 1;
        System.out.println(name + " was born in " + birthdayPassed + " or " + birthdayNotYet + ".");

        input.close();
    }
}

/*
 * Think About It
 *
 * 1. Valid-age condition: age >= 18 && age <= 65
 *    The invalid condition is age < 18 || age > 65. Negating it with De Morgan's Laws:
 *      !(age < 18 || age > 65)
 *      = !(age < 18) && !(age > 65)    (the || flips to && and each part is negated)
 *      = age >= 18 && age <= 65
 *    So the loop keeps going while the input is invalid, which is NOT valid.
 *
 * 2. Age only counts full years so if the birthday has already happened this year, the 
 *    birth year is currentYear - age. If it hasn't happened yet, the person is still
 *    one year "behind," so it's currentYear - age - 1.
 *
 * 3. Typing "fifty" makes nextInt() throw an InputMismatchException, because the token
 *    isn't an int. The do-while never gets to check the range; the program crashes with
 *    a stack trace instead of re-prompting.
 */