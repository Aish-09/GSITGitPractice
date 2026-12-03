package practice_Upgrade;


/*
 * WHAT IS A THREAD?
 * [Certain] A thread is the smallest unit of CPU execution managed within a process. In Java,
 * `java.lang.Thread` represents a thread of execution inside the JVM (mapped to an OS thread).
 *
 * WHY IS A THREAD USED & WHAT IS ITS PURPOSE?
 * [Certain] Threads allow independent tasks to make progress concurrently instead of blocking one
 * sequential flow. Their purpose is to keep applications responsive during waits/I/O and utilize
 * available CPU cores when independent work can run in parallel.
 *
 * WHAT (THIS CLASS): Defines `MyThreadB` implementing `java.lang.Runnable` instead of extending `Thread`.
 * WHY (THIS CLASS): Separates the task definition (`run()`) from the thread execution mechanism (`Thread`),
 *                    allowing `MyThreadB` to extend another class if needed (Java has single class inheritance).
 * WHO: Backend engineers, SDETs, and test automation engineers designing reusable worker tasks.
 * WHERE: Runs inside the JVM (`Program7_Thread` in `package day14` on Eclipse/JDK).
 * WHEN: Use `Runnable` whenever you want a reusable task that can be run on a `Thread` or submitted to an executor/pool.
 * HOW: Implement `Runnable` and define the task inside `public void run()`.
 * REAL-WORLD USAGE: In test automation or backend services, keeping task logic inside `Runnable` (or a test task)
 *                   lets you run the same job across multiple workers without tying task code to raw thread creation.
 */
class MyThreadB implements Runnable {
    /*
     * WHAT: Overrides `run()` to execute the task when a `Thread` starts.
     * WHY: `run()` holds the actual work; printing `Thread.currentThread().getId()` shows which thread
     *      executed that iteration (notice in the console output—`15, 18, 16, 14, 17`—the order is non-deterministic
     *      because the OS/JVM thread scheduler decides execution order).
     * WHO: Engineers and QA/SDETs verifying concurrent execution order and thread isolation.
     * WHERE: Executed on each newly created `Thread` instance once `thread.start()` schedules it.
     * WHEN: Invoked asynchronously by the JVM after `thread.start()` is called (not when `new Thread(t2)` is constructed).
     * HOW: Retrieve the active thread via `Thread.currentThread()` and read its ID with `getId()`. Note that
     *      `ChromeDriver driver = new ChromeDriver();` is commented out here.
     * REAL-WORLD USAGE: In real browser/API automation (such as Selenium/WebDriver or parallel test runners),
     *                   spawning a separate `WebDriver` instance per concurrent thread avoids cross-thread state
     *                   collisions—though launching real browsers inside a raw `for` loop without a bounded pool or
     *                   driver lifecycle management can quickly exhaust RAM and CPU in real CI/CD runs.
     */
    public void run() {
        // ChromeDriver driver = new ChromeDriver();
        System.out.println(Thread.currentThread().getId());
    }
}

public class Program7_Thread {
    public static void main(String[] args) {
        /*
         * WHAT: Loops 5 times (`i = 1` to `i <= 5`) to create a `MyThreadB` task, wrap it in a `Thread`, and call `start()`.
         * WHY: Launches 5 separate threads so their `run()` methods can execute concurrently rather than sequentially.
         *      Also note: `t2` and `thread` are local variables reassigned on each loop iteration, while each started
         *      thread stays alive until its `run()` completes.
         * WHO: Engineers and SDETs learning multi-threading—and teams deciding how to scale parallel execution safely.
         * WHERE: Runs in `main` on the JVM, spawning 5 threads for `Program7_Thread`.
         * WHEN: Use `thread.start()` to start a new thread asynchronously; do NOT call `thread.run()` directly if you want
         *       a separate thread (calling `run()` runs synchronously on the current thread).
         * HOW: Instantiate `MyThreadB t2 = new MyThreadB();`, pass `t2` into `Thread thread = new Thread(t2);`,
         *      and call `thread.start()`.
         * REAL-WORLD USAGE: In production systems, creating raw `new Thread(...)` inside a loop is usually replaced by a
         *                   bounded thread pool (`ExecutorService`) or test framework parallel worker configuration so traffic
         *                   spikes or large test suites don't overwhelm memory or CPU context switching.
         */
        for (int i = 1; i <= 5; i++) {
            MyThreadB t2 = new MyThreadB();
            Thread thread = new Thread(t2);
            thread.start();
        }
    }
}