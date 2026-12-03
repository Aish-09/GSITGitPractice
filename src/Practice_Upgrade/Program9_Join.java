package practice_Upgrade;

/*
 * ============================================================================
 * FULL PROGRAM DETAILS & WH QUESTIONS GUIDE
 * ============================================================================
 *
 * WHAT is the concept of this program?
 * - Cross-Thread Visibility ('volatile' in 'class Test'): The 'volatile'
 *   keyword on 'int id' tells the JVM/CPU not to cache stale copies of 'id'
 *   in a thread's local register/cache—every read comes directly from main
 *   memory and every write flushes immediately to main memory, establishing a
 *   happens-before visibility guarantee across threads. (Note: 'volatile' alone
 *   does NOT make compound operations like 'id++' atomic or replace locks.)
 * - Thread Lifecycle & Synchronization ('Thread.start()' and 'Thread.join()'):
 *   'MyThreadE' extends 'Thread' and overrides 'run()' to print "Hello". In
 *   'Program9_Join.main()', 't1.start()' launches 't1' asynchronously, and
 *   't1.join()' pauses the 'main' thread until 't1' finishes 'run()' before
 *   printing "Bye".
 *
 * WHY is it used?
 * - Preventing Stale Reads ('volatile'): Avoids situations where one thread
 *   updates a shared state flag or ID and another thread keeps reading an
 *   outdated cached value.
 * - Enforcing Execution Order ('join()'): Guarantees prerequisite work in a
 *   worker thread finishes before the calling thread executes dependent steps
 *   or shuts down.
 * - Avoiding Race Conditions on Completion: Ensures "Hello" is printed before
 *   "Bye" rather than letting 'main' and 't1' race unpredictably.
 *
 * HOW is it used?
 * - 'volatile': Declare a field with the 'volatile' modifier (e.g.,
 *   'volatile int id;') when multiple threads read/write it directly without
 *   compound read-modify-write races.
 * - 'Thread' & 'join()':
 *   1. Extend 'Thread' (or implement 'Runnable') and override 'run()'.
 *   2. Create the thread instance ('MyThreadE t1 = new MyThreadE();') -> NEW.
 *   3. Call 't1.start()' (not 'run()') to start a new thread -> RUNNABLE.
 *   4. Call 't1.join()' to block the current thread until 't1' finishes ->
 *      WAITING until 't1' reaches TERMINATED, declaring or catching
 *      'InterruptedException'.
 *
 * WHERE is it implemented in real-world scenarios?
 * - 'volatile': Lightweight status/cancellation/config flags across threads
 *   (such as a 'volatile boolean running' stop signal or a 'volatile int'
 *   latest job/trace ID read by monitoring threads).
 * - 'join()': Parallel task aggregation, batch/report workers, and test setup
 *   or background worker teardown where the main flow must wait for worker
 *   threads to finish before proceeding.
 * ============================================================================
 */
class Test1 {
    // 'volatile' ensures reads/writes to 'id' are visible across threads via main memory
    // (though compound updates like id++ still require atomic classes or synchronization)
    volatile int id;
}

class MyThreadE extends Thread {

    // Overrides Thread.run() to define the task run by worker thread 't1'
    @Override
    public void run() {
        // Executed on thread 't1' after t1.start() schedules it
        System.out.println("Hello");
    }
}

public class Program9_Join {

    // Main thread entry point; declares InterruptedException required by join()
    public static void main(String[] args) throws InterruptedException {
        // Step 1: Instantiate worker thread 't1' (state: NEW)
        MyThreadE t1 = new MyThreadE();

        // Step 2: Start 't1' so it runs run() on its own call stack (state: RUNNABLE)
        t1.start();

        // Step 3: Pause the 'main' thread until 't1' finishes execution (state: TERMINATED)
        t1.join();

        // Step 4: Runs only after 't1' completes and prints "Hello"
        System.out.println("Bye");
    }
}