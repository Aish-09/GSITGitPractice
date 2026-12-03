package practice_Upgrade;
	

//WHAT: Extends java.lang.Thread to define a custom worker thread class.
//WHY: Separates concurrent task logic from the main execution thread.
//WHO: Backend/SDET engineers building background or parallel execution routines.
//WHERE: Runs inside the JVM (`java.lang.Thread` mapped to an OS thread).
//WHEN: Instantiated when concurrent work must run independently of the caller.
//HOW: Override `public void run()` so the JVM executes this body when the thread starts.
class MyThreadA extends Thread {
 @SuppressWarnings("deprecation")
public void run() {
     // WHAT: Prints ID, name, priority, runtime class, and current thread state.
     // WHY: Shows how each worker thread has its own identity and scheduling metadata.
     // WHO: QA/automation or backend engineers diagnosing parallel runs or thread dumps.
     // WHERE: Executed on the newly spawned thread once scheduled by the JVM.
     // WHEN: Triggered asynchronously after `start()` hands control to the scheduler.
     // HOW: Read `Thread.currentThread()` properties (`getId()`, `getName()`, `getPriority()`, `getClass()`, `getState()`).
     // REAL-WORLD USAGE: Inspecting worker thread names/states in logs when debugging slow batch jobs or stuck workers.
     System.out.print(Thread.currentThread().getId() + " ");
     System.out.print(Thread.currentThread().getName() + " ");
     System.out.print(Thread.currentThread().getPriority() + " ");
     System.out.print(Thread.currentThread().getClass() + " ");
     System.out.println(Thread.currentThread().getState());
 }
}

public class Program6_Thread {
 @SuppressWarnings("deprecation")
public static void main(String[] args) {
     // WHAT: Prints metadata for the `main` thread before spawning child threads.
     // WHY: Establishes a baseline showing `main` (default priority 5, `RUNNABLE`) runs first.
     // WHO: Engineers verifying entry-point execution flow and thread hierarchy.
     // WHERE: Runs on the JVM's initial `main` thread.
     // WHEN: At program startup before any worker threads are created.
     // HOW: Call `Thread.currentThread()` directly inside `main`.
     // REAL-WORLD USAGE: Verifying startup/orchestrator thread context before kicking off background tasks.
     System.out.print(Thread.currentThread().getId() + " ");
     System.out.print(Thread.currentThread().getName() + " ");
     System.out.print(Thread.currentThread().getPriority() + " ");
     System.out.print(Thread.currentThread().getClass() + " ");
     System.out.println(Thread.currentThread().getState());

     // WHAT: Loops twice to create `MyThreadA` instances and call `start()`.
     // WHY: Launches concurrent threads instead of sequential blocking calls; note `t1` reference is reassigned on iteration 2 while both started threads keep running.
     // WHO: Engineers learning thread creation—and production teams deciding whether to use a pool instead.
     // WHERE: Spawns threads in the JVM; in real systems, `ExecutorService` or virtual threads usually replace raw `new Thread()` loops.
     // WHEN: Use `start()` (not `run()`) when asynchronous execution is desired; use a bounded pool when count is driven by dynamic/high traffic.
     // HOW: `new MyThreadA()` allocates the thread object; `t1.start()` registers it with the JVM/OS scheduler to invoke `run()`.
     // REAL-WORLD USAGE: A payment/webhook worker pool reuses bounded threads rather than spawning raw threads in an unbounded request loop (preventing `OutOfMemoryError` or CPU thrashing).
     for (int i = 1; i <= 2; i++) {
         MyThreadA t1 = new MyThreadA();
         t1.start();
     }
 }
}