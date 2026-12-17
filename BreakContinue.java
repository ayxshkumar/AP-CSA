/**
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    Activity 2.07a.4 — Break/Continue
 * Due Date:      December 11, 2026
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BreakContinue
{
    public static void main(String[] args)
    {
        // Run stamp (2.06a): shows when the program was run
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + LocalDateTime.now().format(stamp));

        Scanner input = new Scanner(System.in);

        // part A: continue skips multiples of 3
        System.out.print("Add the numbers from 1 to: ");
        int n = input.nextInt();

        int i = 0;
        int sum = 0;
        System.out.print("Added:");
        while (i < n)
        {
            // increment at the top so continue can't skip it
            i++;
            if (i % 3 == 0)
            {
                continue;
            }
            System.out.print(" " + i);
            sum += i;
        }
        System.out.println();
        System.out.println("Sum without multiples of 3: " + sum);

        // If i++ were at the bottom, after the continue: when i reached 3, continue would jump
        // back to the condition without ever incrementing, so i would stay 3 forever.

        // part B: break out of the vault loop as soon as the code is right
        final int CODE = 4721;
        final int MAX_TRIES = 4;
        int tries = 0;
        boolean unlocked = false;

        System.out.println("\n=== VAULT ===");
        while (tries < MAX_TRIES)
        {
            System.out.print("Enter code (" + (MAX_TRIES - tries) + " left): ");
            int guess = input.nextInt();
            tries++;
            if (guess == CODE)
            {
                unlocked = true;
                break;
            }
            System.out.println("Wrong code.");
        }

        if (unlocked)
        {
            System.out.println("Vault unlocked after " + tries + " tries!");
        }
        else
        {
            System.out.println("LOCKED OUT.");
        }

        // part C: Part A again with an if instead of continue
        int j = 0;
        int sumC = 0;
        while (j < n)
        {
            j++;
            if (j % 3 != 0)
            {
                sumC += j;
            }
        }
        System.out.println("\nPart C sum (no continue): " + sumC);

        input.close();
    }
}

/*
 * Think About It
 *
 * 1. tries is 4 in two different situations: the user got the code right on the 4th try, or
 *    the user missed all 4 and got locked out.
 *
 * 2. The version without continue is easier to read. The if (j % 3 != 0) says directly which
 *    numbers get added, so you don't have to trace where continue jumps to. It also can't
 *    cause the infinite-loop trap, because nothing skips the increment.
 *
 * 3. Prediction: 1 3
 *    i = 1: prints "1 ". i = 2: continue skips the print. i = 3: prints "3 ".
 *    i = 4: break ends the loop before printing, so 4 and 5 never print.
 */