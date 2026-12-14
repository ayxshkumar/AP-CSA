/*
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    2.07a.1 - GuessingGame
 * Due Date:      12/11/26
 *
 * Description:   The computer picks a secret number from 1 to 100 and the player
 *                guesses until they get it. A do-while loop gives hot/cold hints and
 *                a direction after each wrong guess, counts the tries, and uses
 *                LocalDateTime and Duration to report how long the player took.
 */

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    // set TEST_MODE to true to use the seed and show the secret number
    private static final boolean TEST_MODE = true;
    private static final long SEED = 4;

    public static void main(String[] args) {
        // Run stamp (2.06a); start is saved to time the game
        LocalDateTime start = LocalDateTime.now();
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + start.format(stamp));

        Scanner input = new Scanner(System.in);

        Random rand;
        if (TEST_MODE) {
            // same secret every run, so it can be tested
            rand = new Random(SEED);
        } else {
            rand = new Random();
        }
        // 1 to 100
        int secret = rand.nextInt(100) + 1;

        System.out.println("I'm thinking of a number from 1 to 100.");
        if (TEST_MODE) {
            System.out.println("[TEST MODE] secret = " + secret);
        }

        int tries = 0;
        int guess;

        // the player must guess at least once, so the check comes at the end
        do {
            System.out.print("Your guess: ");
            guess = input.nextInt();

            if (guess < 1 || guess > 100) {
                // not a try
                System.out.println("Out of range! Pick 1 to 100.");
            } else {
                tries++;
                int distance = Math.abs(guess - secret);

                if (distance == 0) {
                    System.out.println("Correct!");
                } else {
                    String hint;
                    if (distance <= 3) {
                        hint = "Burning hot!";
                    } else if (distance <= 10) {
                        hint = "Warm.";
                    } else if (distance <= 25) {
                        hint = "Cool.";
                    } else {
                        hint = "Freezing!";
                    }

                    String direction = (guess < secret) ? "Go higher." : "Go lower.";
                    System.out.println(hint + " " + direction);
                }
            }
        } while (guess != secret);

        long seconds = Duration.between(start, LocalDateTime.now()).getSeconds();
        String tryWord = (tries == 1) ? "try" : "tries";
        String secondWord = (seconds == 1) ? "second" : "seconds";

        System.out.println("Congratulations! You found " + secret + " in " + tries + " "
                + tryWord + " and " + seconds + " " + secondWord + ".");

        input.close();
    }
}

/*
 * Think About It
 *
 * 1. A do-while runs its body before it checks the condition, and the player has to
 *    guess at least once before there is anything to check. With a while loop, the
 *    condition guess != secret would be checked before guess has a value, so you
 *    would have to set guess to something that can never be the secret first.
 * 
 * 2. The loop condition is: while (guess != secret)
 *    The loop stops when the condition is false: !(guess != secret), which is
 *    guess == secret. Written the long way, the condition is
 *    (guess < secret || guess > secret). By De Morgan's law,
 *    !(guess < secret || guess > secret) is (guess >= secret && guess <= secret),
 *    which is only true when guess == secret.
 *
 * 3. 7 guesses. Each wrong guess at the middle of the range leaves at most half of
 *    the numbers: 100 -> 50 -> 25 -> 12 -> 6 -> 3 -> 1 after 6 guesses, and the 7th
 *    guess is that last number. This matches 2^7 = 128, the first power of 2 that
 *    is at least 100 (2^6 = 64 is too small).
 */