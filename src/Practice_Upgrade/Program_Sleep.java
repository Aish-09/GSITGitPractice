package practice_Upgrade;

/*
 * ============================================================================
 * WHAT is the concept of this program?
 * - Thread Execution Control (Timed Suspension): Pauses the currently executing
 *   thread ('main') for a specified duration using Thread.sleep(long millis).
 * - Checked Exception Propagation ('throws InterruptedException'): Because
 *   another thread can interrupt a sleeping thread, Java requires handling or
 *   declaring InterruptedException (here 'throws Exception' in the screen code
 *   is narrowed to 'throws InterruptedException' for cleaner specificity).
 * - Sequential Output with Pauses: Prints "one", pauses 2000 ms (2 seconds),
 *   prints "two", pauses 2000 ms (2 seconds), then prints "three", "four",
 *   and "five" immediately without additional sleeps.
 *
 * WHY is it used?
 * - Rate Limiting / Throttling: Prevents rapid back-to-back calls from
 *   overwhelming an external API, endpoint, or shared resource.
 * - Simulating Delay / Latency: Helps test how callers behave when an action
 *   or response takes a fixed amount of time.
 * - Simple Fixed Polling: Provides a basic pause between retry checks when
 *   no full wait/polling framework is needed.
 *
 * HOW is it used?
 * - Call Thread.sleep(millis) passing time in milliseconds (2000 = 2 seconds).
 * - Declare 'throws InterruptedException' on the method or wrap the call in a
 *   try-catch block (restoring interrupt status with
 *   Thread.currentThread().interrupt() if caught).
 * - Note: Thread.sleep() pauses only the current thread and does NOT release
 *   any object monitor/lock held by that thread.
 *
 * WHERE is it implemented in real-world scenarios (and where to avoid it)?
 * - Real-world fit: Throttling batch requests to rate-limited APIs/webhooks,
 *   adding fixed backoff intervals between startup health/retry checks, or
 *   simulating timed delays in simple scripts/utilities.
 * - Where to avoid: Do NOT rely on Thread.sleep() for dynamic UI element or
 *   page-load waits in Selenium/Playwright test suites—hardcoded delays cause
 *   flaky tests when loads run slow and waste execution time when loads run fast.
 * ============================================================================
 */
public class Program_Sleep {

    // Entry point of the Java application; declares InterruptedException for Thread.sleep
    public static void main(String[] args) throws InterruptedException {
        // Print first step immediately to standard output
        System.out.println("one");
        // Pause the current thread for 2000 milliseconds (2 seconds)
        Thread.sleep(2000);

        // Print second step after the first 2-second pause
        System.out.println("two");
        // Pause the current thread for another 2000 milliseconds (2 seconds)
        Thread.sleep(2000);

        // Remaining steps execute sequentially with no sleep calls between them
        System.out.println("three");
        System.out.println("four");
        System.out.println("five");
    }
}
