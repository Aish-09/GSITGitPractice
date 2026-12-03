package practice_Upgrade;

//WHAT: Declares the 'practice' package to keep this date-time example organized with your other practice classes.
//WHY: Named packages prevent default-package conflicts and mirror clean project/test folder structure.
//WHEN: Use whenever writing reusable or structured practice code outside quick scratchpad experiments.
//HOW: Put 'package practice;' as the first non-comment line and store the file under src/practice/.
package practice_Upgrade;

//WHAT: Imports LocalDateTime and DateTimeFormatter from the modern java.time API.
//WHY: java.time is immutable, thread-safe, and far clearer than legacy Date/Calendar classes.
//WHEN: Import these whenever parsing, formatting, or inspecting dates and times in Java 8+.
//HOW: Import java.time.LocalDateTime for date-time values and java.time.format.DateTimeFormatter for custom patterns.
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//WHAT: Demonstrates parsing a custom date-time string, reading date-time fields, and getting the current timestamp.
//WHY: Shows how pattern tokens (like dd/MM/yyyy HH:mm:ss) map text to a LocalDateTime object without manual string splitting.
//WHEN: Use during Java date/time practice or when validating timestamps/dates in test automation or backend utilities.
//HOW: Define a DateTimeFormatter pattern, parse the input string with LocalDateTime.parse(...), and call getters or LocalDateTime.now().
public class DateTimePractice {

 // WHAT: Entry point running date-time formatting, parsing, field extraction, and current clock lookup.
 // WHY: Lets you verify pattern behavior and console output immediately in one standalone run.
 // WHEN: Executed directly in Eclipse/IDE or from the terminal.
 // HOW: Declare standard 'public static void main(String[] args)' inside the class.
 public static void main(String[] args) {
     // WHAT: Creates a formatter expecting two-digit day/month, four-digit year, and 24-hour HH:mm:ss time.
     // WHY: Case matters in DateTimeFormatter ('MM' is month, 'mm' is minute; 'HH' is 00-23, 'hh' is 01-12).
     // WHEN: Use whenever input or display strings follow a specific custom layout rather than ISO-8601.
     // HOW: Call DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").
     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

     // WHAT: Parses the literal date-time string into a LocalDateTime instance using the custom formatter.
     // WHY: Converts raw string data into a strongly typed date-time object so you can query day, hour, or comparisons.
     // WHEN: Use when reading timestamps from test data, logs, or API responses in a known format.
     // HOW: Pass both the string and formatter to LocalDateTime.parse("23/11/2026 16:30:00", formatter).
     LocalDateTime givenDay = LocalDateTime.parse("23/11/2026 16:30:00", formatter);

     // WHAT: Prints the parsed LocalDateTime in default ISO-8601 format (YYYY-MM-DDTHH:mm:ss).
     // WHY: Confirms that parsing succeeded and shows how LocalDateTime formats by default.
     // WHEN: Use when inspecting parsed date-time values during debugging or logging.
     // HOW: Pass givenDay to System.out.println(...).
     System.out.println(givenDay);

     // WHAT: Prints the day of the week (e.g., MONDAY) for the parsed date.
     // WHY: Extracts calendar context quickly without manual date math.
     // WHEN: Use when assertions or business rules depend on weekday vs. weekend.
     // HOW: Call givenDay.getDayOfWeek() and print the result.
     System.out.println(givenDay.getDayOfWeek());

     // WHAT: Prints the hour of the day in 24-hour format (0 to 23).
     // WHY: Helps verify AM/PM vs. 24-hour parsing accuracy (16 -> 16, not 4 PM ambiguity).
     // WHEN: Use when checking time-of-day windows, schedules, or logs.
     // HOW: Call givenDay.getHour() and print the integer value.
     System.out.println(givenDay.getHour());

     // WHAT: Captures the current date and time from the system clock.
     // WHY: Useful for generating dynamic timestamps or comparing against a reference time.
     // WHEN: Use when creating runtime timestamps or checking current date/time values.
     // HOW: Call LocalDateTime.now() and store it in a LocalDateTime variable.
     LocalDateTime current = LocalDateTime.now();

     // WHAT: Prints the current local date-time value to the console.
     // WHY: Verifies the live clock reading captured by LocalDateTime.now().
     // WHEN: After initializing 'current' with LocalDateTime.now().
     // HOW: Pass current to System.out.println(...).
     System.out.println(current);
 }
}