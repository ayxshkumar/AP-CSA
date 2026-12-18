/**
 * Name:          Ayush Kumar
 * Partner:       None
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    2.12.1
 * Due Date:      12/11/26
 */

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class EventTimer
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers should the loop add? ");
        long n = sc.nextLong();

        // sum must be a long: 1 + 2 + ... + 1,000,000,000 is far past the int limit
        long sum = 0;

        // Time stamps right before and right after the loop (2.06a)
        LocalTime start = LocalTime.now();
        for (long i = 1; i <= n; i++)
        {
            sum += i;
        }
        LocalTime end = LocalTime.now();

        Duration elapsed = Duration.between(start, end);
        DateTimeFormatter clock = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

        System.out.println("Start time: " + start.format(clock));
        System.out.println("End time:   " + end.format(clock));
        System.out.println("Sum of 1 to " + n + " = " + sum);
        System.out.println("Elapsed:    " + elapsed.toMillis() + " ms ("
                + elapsed.toNanos() + " ns)");

        sc.close();
    }
}

/*
 * Recorded times (my computer, VS Code)
 *
 *   n = 1,000,000        ->  9 ms  (9000 ns)
 *   n = 100,000,000      ->  48 ms  (48000 ns)
 *   n = 1,000,000,000    ->  496 ms  (496000 ns)
 *
 * Pattern: [fill in after running]
 *
 * Think About It
 *
 * 1. When n grows 10 times bigger, the time grows about 10 times too, because the loop does
 *    exactly n additions, so the work grows in direct proportion to n (linear growth).
 *
 * 2. The sum of 1 through n is n(n + 1) / 2. For n = 1,000,000,000 that's
 *    500,000,000,500,000,000, but the largest int (Integer.MAX_VALUE) is only
 *    2,147,483,647 (2^31 - 1). An int sum would overflow and wrap around to wrong or
 *    negative values once it passed that, which already happens at n = 65,536.
 *
 * 3. LocalTime reads the computer's wall clock, which only updates in small steps (often
 *    around a millisecond, depending on the system) and can even be adjusted while the
 *    program runs when the clock syncs. A very short loop can finish between two clock
 *    updates, so it reads as 0 ms. System.nanoTime() is a timer made only for measuring
 *    elapsed time: it counts in much finer steps and never jumps when the clock is reset.
 */