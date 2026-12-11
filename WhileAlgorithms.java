/*
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    2.07.2 - WhileAlgorithms
 * Due Date:      12/11/26
 *
 * Description:   Three while-loop algorithms, each a different loop pattern.
 *                Program 1 decides if a divisor is a factor using repeated subtraction.
 *                Program 2 prints the digits of an integer, last digit first.
 *                Program 3 reads numbers until the sentinel q or Q, then prints the
 *                sum and the average.
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class WhileAlgorithms {
    public static void main(String[] args) {
        // Run stamp (2.06a)
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + LocalDateTime.now().format(stamp));

        Scanner input = new Scanner(System.in);

        // is it a factor of the number
        System.out.println("Enter the number:");
        int number = input.nextInt();
        System.out.println("Enter the divisor:");
        int divisor = input.nextInt();

        // reject a divisor of 0 or less before calling isFactor
        while (divisor <= 0) {
            System.out.println("The divisor must be greater than 0. Enter the divisor:");
            divisor = input.nextInt();
        }

        if (isFactor(number, divisor)) {
            System.out.println(divisor + " is a factor of " + number);
        } else {
            System.out.println(divisor + " is not a factor of " + number);
        }
        System.out.println();

        // get the digits
        System.out.println("Enter a positive integer:");
        int num = input.nextInt();
        extractDigits(num);
        System.out.println();

        // calcualte the sum and the average
        int sum = 0;
        int count = 0;

        // read the first entry before the loop
        System.out.println("Enter a number, or the letter 'q' to end the sequence:");
        String entry = input.next();

        // keep going until the sentinel q or Q appears
        while (!entry.equals("q") && !entry.equals("Q")) {
            sum += Integer.parseInt(entry);
            count++;

            // read the next entry at the bottom of the loop
            System.out.println("Enter a number, or the letter 'q' to end the sequence:");
            entry = input.next();
        }

        if (count == 0) {
            System.out.println("No numbers were entered.");
        } else {
            double average = (double) sum / count;
            System.out.println("The sum is: " + sum);
            System.out.println("The average is: " + average);
        }

        input.close();
    }

    /**
     * Decides whether divisor divides number evenly without using % or /.
     * Keeps subtracting the divisor; if exactly 0 is left, it is a factor.
     * Precondition: divisor > 0
     */
    public static boolean isFactor(int number, int divisor) {
        int remaining = Math.abs(number);   // so negative numbers work too

        while (remaining >= divisor) {
            remaining = remaining - divisor;
        }

        return remaining == 0;
    }

    /**
     * Prints each digit of num on its own line, last digit first.
     */
    public static void extractDigits(int num) {
        num = Math.abs(num);

        // 0 has one digit, but the loop below would never run for it
        if (num == 0) {
            System.out.println(0);
        }

        while (num > 0) {
            // the last digit
            System.out.println(num % 10);
            // remove the last digit
            num = num / 10;
        }
    }
}

/*
 * Why a divisor of 0 would run forever:
 * isFactor loops while remaining >= divisor. If divisor is 0, then remaining - 0
 * never gets smaller, and remaining >= 0 stays true for any number that is 0 or
 * more.
 */

/*
 * Think About It
 *
 * 1. isFactor(104, 13) runs the loop 8 times (104 -> 91 -> 78 -> 65 -> 52 -> 39 ->
 *    26 -> 13 -> 0). isFactor(1000000, 1) runs it 1,000,000 times. The number of
 *    passes grows with number / divisor, so the algorithm gets slow for big numbers
 *    with small divisors.
 *
 * 2. To print 5, 4, 3, 2, 1 for 54321, you need the first digit first, but % 10
 *    only gives the last digit. One way is to find the biggest power of 10 that fits
 *    (10000 for 54321), then print num / power and use num % power and power / 10
 *    to move to the next digit.
 *
 * 3. The loop condition has to check an entry before it is added to the sum. Reading
 *    the first entry before the loop lets the condition test it right away, so if
 *    the user types q first, the loop never runs and nothing is added. Reading the
 *    next entry at the bottom means the condition checks it before the next pass,
 *    so the q itself is never passed to Integer.parseInt (which would crash).
 */