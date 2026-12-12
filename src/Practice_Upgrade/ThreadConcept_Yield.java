package practice_Upgrade;

/*
 * ============================================================================
 * INTERVIEW CHEAT SHEET: MULTITHREADING, THREAD PRIORITY & Thread.yield()
 * ============================================================================
 *
 * 1. WHAT IS THIS PROGRAM ABOUT? (THE CONCEPT)
 *    - Multithreading: Running two or more independent paths of execution
 *      (threads) concurrently inside a single Java program.
 *    - Thread Priority: A numeric hint (1 to 10) assigned to a thread that
 *      suggests its relative importance to the thread scheduler.
 *      * Thread.MIN_PRIORITY  = 1
 *      * Thread.NORM_PRIORITY = 5 (Default for every new thread)
 *      * Thread.MAX_PRIORITY  = 10
 *    - Thread.yield(): A static method in the Thread class that acts as a
 *      polite "hint" from the currently running thread to the JVM thread
 *      scheduler saying: "I am willing to pause my current CPU turn so other
 *      waiting threads of the same or higher priority can run."
 *
 * 2. WHY IS IT USED?
 *    - To improve CPU utilization and responsiveness when a non-critical or
 *      background task is running alongside more urgent tasks.
 *    - Instead of a lower-priority task hogging the CPU while a high-priority
 *      task waits, yield() gives the scheduler an opportunity to switch context
 *      to more urgent threads.
 *
 * 3. HOW DOES IT WORK UNDER THE HOOD?
 *    - Step 1: A class implements the Runnable interface and defines the task
 *      inside the run() method.
 *    - Step 2: Thread objects wrap the Runnable task and are started using
 *      start() (which creates a new call stack; calling run() directly would
 *      NOT create a new thread).
 *    - Step 3: Inside run(), the thread checks its own priority. If it is NOT
 *      MAX_PRIORITY (10), it calls Thread.yield().
 *    - Step 4: The thread conceptually moves from the "Running" state back to
 *      the "Runnable" (ready-to-run) pool.
 *    - IMPORTANT INTERVIEW CATCH:
 *      * yield() is ONLY a hint—the OS/JVM scheduler can completely ignore it
 *        and immediately pick the exact same thread again.
 *      * yield() does NOT release any synchronized locks/monitors held by the
 *        thread.
 *      * Unlike sleep(ms), yield() takes no time parameter and gives zero
 *        guarantee of how long (or if) the thread pauses.
 *
 * 4. WHERE IS THIS IMPLEMENTED IN REAL-WORLD SCENARIOS?
 *    - Background vs. Foreground Tasks: In desktop/mobile apps or backend
 *      services, a background log-cleanup or analytics-sync thread may yield CPU
 *      cycles so user-facing requests or critical payment threads finish first.
 *    - Spin-Wait Loops (Low-Level Concurrency): When a thread is polling a
 *      flag for a few nanoseconds before taking a lock, calling Thread.yield()
 *      prevents burning 100% of a CPU core unnecessarily.
 *    - QA / Test Automation Reality Check (Crucial for Interviews):
 *      * We DO use multithreading (via TestNG parallel execution, ExecutorService,
 *        or ThreadLocal<WebDriver>) to run Selenium/Playwright browser tests
 *        in parallel across multiple threads.
 *      * We NEVER use Thread.yield() or Thread.sleep() to control execution
 *        order between test threads—because yield() is non-deterministic and
 *        causes flaky tests. In real automation frameworks, we use explicit
 *        synchronization tools like CountDownLatch, CompletableFuture, or
 *        ThreadLocal isolation instead.
 * ============================================================================
 */

// WHAT: A task class implementing Runnable (preferred over extending Thread
// because Java supports implementing multiple interfaces, keeping inheritance free).
class MyThreadC implements Runnable {

    // HOW: Every thread executes the code inside run() once start() is invoked.
    @Override
    public void run() {
        // Capture current thread details for clear console tracing
        Thread current = Thread.currentThread();

        System.out.println("Thread started   -> Name: " + current.getName()
                + " | ID: " + current.getId()
                + " | Priority: " + current.getPriority());

        // HOW & WHY: Check if the running thread has less than MAX_PRIORITY (10).
        // If it is a normal/low-priority thread, politely offer the CPU to
        // higher-priority threads waiting in the Runnable pool.
        if (current.getPriority() != Thread.MAX_PRIORITY) {
            System.out.println("Yielding CPU     -> Name: " + current.getName()
                    + " (Priority " + current.getPriority() + " != 10)");
            Thread.yield(); // Hint to scheduler: "Let higher-priority threads go first"
        }

        System.out.println("Thread completed -> Name: " + current.getName()
                + " | ID: " + current.getId());
    }
}

public class ThreadConcept_Yield {

    public static void main(String[] args) {

        // 1. Create the Runnable task instances
        MyThreadC t1 = new MyThreadC();
        MyThreadC t2 = new MyThreadC();

        // 2. Wrap tasks inside Thread objects and give them readable names
        Thread thread1 = new Thread(t1, "Worker-NormalPriority");
        Thread thread2 = new Thread(t2, "Worker-MaxPriority");

        // 3. Configure priorities BEFORE calling start()
        // thread1 keeps default NORM_PRIORITY (5), so its if-condition will be TRUE
        // and it will call Thread.yield().
        thread1.setPriority(Thread.NORM_PRIORITY); // 5

        // thread2 gets MAX_PRIORITY (10), so its if-condition will be FALSE
        // and it will execute without yielding.
        thread2.setPriority(Thread.MAX_PRIORITY);  // 10

        // 4. Start both threads asynchronously.
        // INTERVIEW TIP: Always call start(), NEVER run().
        // start() registers the thread with the JVM Thread Scheduler for parallel execution.
        thread1.start();
        thread2.start();
    }
}
