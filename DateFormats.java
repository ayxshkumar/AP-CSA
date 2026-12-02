/*
 * Name:        Ayush Kumar
 * Partner:     None
 * Course:      AP Computer Science A, Period 5
 * Instructor:  Mr. Virak
 * Assignment:  2.06a.2 — Date Formatting Challenge
 * Due Date:    12/2/26
 *
 * Description: Formats the current date and time several ways with
 *              DateTimeFormatter, shows that java.time objects are immutable,
 *              and demonstrates the common mm vs. MM pattern mistake.
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateFormats
{
    public static void main(String[] args)
    {
        LocalDateTime now = LocalDateTime.now();

        // formatters for the three required formats
        DateTimeFormatter iso = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        DateTimeFormatter shortFmt = DateTimeFormatter.ofPattern("MM/dd/yy");
        DateTimeFormatter longFmt = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy HH:mm");

        // My format: h (12-hour clock), a (AM/PM), and D (day of year) are new letters.
        // Text inside single quotes prints literally.
        DateTimeFormatter myFmt = DateTimeFormatter.ofPattern("h:mm a 'on' MMM d '(day' D 'of the year)'");

        System.out.println("ISO format:    " + now.format(iso));
        System.out.println("Short format:  " + now.format(shortFmt));
        System.out.println("Long format:   " + now.format(longFmt));
        System.out.println("My format:     " + now.format(myFmt));

        // plusWeeks returns a NEW object; it does not change now.
        now.plusWeeks(1);
        System.out.println("After now.plusWeeks(1) (not saved): " + now.format(shortFmt));

        LocalDateTime nextWeek = now.plusWeeks(1);
        System.out.println("One week from now:                  " + nextWeek.format(shortFmt));

        // The trap: lowercase mm instead of uppercase MM
        DateTimeFormatter trap = DateTimeFormatter.ofPattern("mm/dd/yy");
        System.out.println("Using mm/dd/yy by mistake: " + now.format(trap));

        /*
         * Explanation: pattern letters are case-sensitive. Uppercase MM means
         * month-of-year, but lowercase mm means minute-of-hour. So "mm/dd/yy"
         * prints the current MINUTE where the month should be (for example,
         * 46/11/26 at 12:46). Java gives no error because mm is a valid
         * pattern; the output is just wrong, which makes the bug easy to miss.
         */
    }
}