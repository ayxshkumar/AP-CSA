/*
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    2.07.1 - UnknownLoops
 * Due Date:      12/11/26
 *
 * Description:   Uses while loops whose number of passes is not known in advance.
 *                Part A doubles a penny each day until it reaches a target amount.
 *                Part B follows the Collatz rules until the number reaches 1,
 *                building the path as a String and counting the steps.
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class UnknownLoops {
    public static void main(String[] args) {
        // Run stamp (2.06a)
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + LocalDateTime.now().format(stamp));

        Scanner input = new Scanner(System.in);

        // doubling penny
        System.out.print("Target amount in dollars: ");
        double target = input.nextDouble();

        // day 1 starts with one penny
        int day = 1;
        double amount = 0.01;

        // keep doubling until the amount reaches or passes the target
        while (amount < target) {
            amount = amount * 2;
            day++;
        }

        System.out.printf("A doubling penny passes $%,.2f on day %d with $%,.2f.%n",
                target, day, amount);

        // collatz sequence
        System.out.print("Starting number for Collatz: ");
        int n = input.nextInt();

        // validation loop: 0 or a negative number would never reach 1
        while (n < 1) {
            System.out.print("Please enter a positive whole number: ");
            n = input.nextInt();
        }

        String path = "" + n;
        int steps = 0;

        // repeat the Collatz rules until the number becomes 1
        while (n != 1) {
            if (n % 2 == 0) {
                // even: divide by 2
                n = n / 2;
            } else {
                // odd: multiply by 3 and add 1
                n = 3 * n + 1;
            }
            path = path + " -> " + n;
            steps++;
        }

        System.out.println(path);
        System.out.println("Reached 1 in " + steps + " steps.");

        input.close();
    }
}

/*
 * Part B Trace Table (starting number 6)
 *
 *  Pass | n before | n != 1? | even/odd | rule applied | n after | steps
 *  ---------------------------------------------------------------------
 *   -   |    6     |    -    |    -     | (start)      |    6    |   0
 *   1   |    6     |  true   |  even    | 6 / 2        |    3    |   1
 *   2   |    3     |  true   |  odd     | 3 * 3 + 1    |   10    |   2
 *   3   |   10     |  true   |  even    | 10 / 2       |    5    |   3
 *   4   |    5     |  true   |  odd     | 5 * 3 + 1    |   16    |   4
 *   5   |   16     |  true   |  even    | 16 / 2       |    8    |   5
 *   6   |    8     |  true   |  even    | 8 / 2        |    4    |   6
 *   7   |    4     |  true   |  even    | 4 / 2        |    2    |   7
 *   8   |    2     |  true   |  even    | 2 / 2        |    1    |   8
 *   -   |    1     |  false  |    -     | loop ends    |    1    |   8
 *
 *  Final path: 6 -> 3 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1
 *  Output: Reached 1 in 8 sequential steps.
 */

/*
 * Think About It
 *
 * 1. When the starting number is 1, the condition n != 1 is false right away, so the
 *    loop body never runs. The program prints "1" and "Reached 1 in 0 steps."
 *
 * 2. With amount <= target, the loop would keep going one extra day whenever the
 *    amount lands exactly on the target; a target of 0.64 stops on day 7
 *    with $0.64 using <, but on day 8 with $1.28 using <=.
 *
 * 3. If the user entered 0, the number is even, so 0 / 2 = 0 again and n never
 *    becomes 1. The loop would run forever, and since path keeps growing, the program
 *    would eventually crash with an OutOfMemoryError. Negative numbers have the same
 *    problem. The validation loop above (while (n < 1)) keeps asking until the user
 *    enters a positive whole number.
 */