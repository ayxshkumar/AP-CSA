/**
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    Activity 2.07a.3 — Vowel/Consonant
 * Due Date:      December 11, 2026
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        // run time (2.06a) shows when the program was run
        DateTimeFormatter stamp = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        System.out.println("Run: " + LocalDateTime.now().format(stamp));

        Scanner input = new Scanner(System.in);
        String str;
        char ch = ' ';
        boolean isLetter = false;

        // re-prompt until the user types exactly one character that is a letter
        do
        {
            System.out.println("Enter a letter");
            str = input.nextLine();
            if (str.length() != 1)
            {
                System.out.println("Please type exactly one character.");
            }
            else
            {
                ch = Character.toLowerCase(str.charAt(0));
                isLetter = ch >= 'a' && ch <= 'z';
                if (!isLetter)
                {
                    System.out.println("That character is not a letter.");
                }
            }
        } while (!isLetter);

        System.out.println();

        // vowel cases fall through to one shared println; everything else is a consonant
        switch (ch)
        {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(str + " is a vowel.");
                break;
            default:
                System.out.println(str + " is a consonant.");
        }

        input.close();
    }
}

/*
 * Think About It
 *
 * 1. It prints 98, not b. A char is stored as its Unicode number ('a' is 97). When you add an
 *    int to a char, Java promotes the char to an int, so 'a' + 1 is the int 98, and println
 *    prints the number.
 *
 * 2. Without a break, a matching case keeps running into the cases below it until it hits a
 *    break. So if ch is 'a', 'e', 'i', 'o', or 'u', execution falls through to the same
 *    println("is a vowel."), then the break stops it before default.
 *
 * 3. It depends on the word: y acts like a vowel in "gym" but a consonant in "yes", so a
 *    single letter can't settle it. If my teacher said y counts as a vowel, I would add one
 *    more case to the group, case 'y':, right before the vowel println so it falls through too.
 */