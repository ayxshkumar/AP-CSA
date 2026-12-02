/*
 * Name:        Ayush Kumar
 * Partner:     None
 * Course:      AP Computer Science A, Period 5
 * Instructor:  Mr. Virak
 * Assignment:  BirthdayCountdown (Extra Credit)
 * Due Date:    12/2/26
 *
 * Description: Reads a birthday month and day, then reports how long until the next
 *              birthday in months and days, plus the total number of days to go.
 */

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayCountdown {
    public static void main(String[] args) {
        Scanner questions = new Scanner(System.in);

        System.out.print("Birthday month (1-12): ");
        int month = questions.nextInt();
        System.out.print("Birthday day: ");
        int day = questions.nextInt();

        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(today.getYear(), month, day);

        // LocalDate is immutable, so plusYears returns a new date that must be reassigned
        if (birthday.isBefore(today)) {
            birthday = birthday.plusYears(1);
        }

        System.out.println("Today:         " + today);
        System.out.println("Next birthday: " + birthday);

        if (birthday.equals(today)) {
            System.out.println("Happy birthday! It's today!");
        } else {
            Period untilBirthday = Period.between(today, birthday);
            int months = untilBirthday.getMonths();
            int days = untilBirthday.getDays();

            String monthWord = (months == 1) ? "month" : "months";
            String dayWord = (days == 1) ? "day" : "days";

            System.out.println("Your birthday is in " + months + " " + monthWord
                    + " and " + days + " " + dayWord + "!");

            long totalDays = ChronoUnit.DAYS.between(today, birthday);
            System.out.println("Total days to go: " + totalDays);
        }

        questions.close();
    }
}