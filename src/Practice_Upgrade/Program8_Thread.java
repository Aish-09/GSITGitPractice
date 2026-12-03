package practice_Upgrade;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * WHAT IS A THREAD & EXECUTORSERVICE?
 * [Certain] A thread is the smallest unit of CPU execution inside a JVM process (mapped to an OS thread),
 * and its purpose is to execute tasks concurrently without blocking other execution flows or wasting CPU cores
 * when independent work can run in parallel. `ExecutorService` is Java's higher-level thread-pool framework
 * that manages thread creation, queuing, and reuse instead of forcing you to manually spawn `new Thread(...)`
 * every time a task arrives.
 *
 * WHAT (THIS CLASS): Defines `Program8_Thread` using `ExecutorService` and `Executors` from `java.util.concurrent`.
 * WHY (THIS CLASS): Replaces raw per-loop `new Thread(...)` creation with a managed pool so worker threads
 *                    are reused across multiple submitted tasks rather than created and discarded repeatedly.
 * WHO: Backend engineers, SDETs, and QA automation engineers building scalable parallel runners or services.
 * WHERE: Runs inside the JVM (`package day14` in `Program8_Thread.java`).
 * WHEN: Use `ExecutorService` whenever running multiple tasks concurrently, especially when task count is
 *       dynamic, frequent, or needs controlled concurrency.
 * HOW: Create an executor via `Executors.newFixedThreadPool(...)`, submit tasks (`submit(...)` or `execute(...)`),
 *      and call `shutdown()` once submission finishes so worker threads can exit cleanly.
 * REAL-WORLD USAGE: A test automation runner, API consumer, or backend job processor reuses a fixed set of worker
 *                   threads across dozens or hundreds of tasks instead of spawning unbounded threads that can
 *                   trigger `OutOfMemoryError` or heavy CPU context switching.
 */
public class Program8_Thread {
    public static void main(String[] args) {
        /*
         * WHAT: Creates a fixed thread pool (`ExecutorService`) and submits tasks (here 20 tasks across 5 threads,
         *       matching the 5 distinct thread IDs `14, 15, 16, 17, 18` seen in the console output).
         * WHY: Reusing a fixed pool of 5 threads for 20 tasks shows how thread IDs repeat (`15, 17, 16, 14, 18...`)
         *      as queued tasks get picked up by available workers—and why non-deterministic thread scheduling
         *      makes print order vary across runs. Note: on your screen, line 9 (`ExecutorService executor=`) is still
         *      incomplete and needs `Executors.newFixedThreadPool(5);`, task submissions, and `executor.shutdown()`.
         * WHO: Engineers and SDETs controlling parallelism, preventing resource exhaustion, and debugging worker logs.
         * WHERE: Executed inside `main` on the JVM (`Executors.newFixedThreadPool` / `ExecutorService`).
         * WHEN: Initialize the pool before submitting tasks, and call `executor.shutdown()` when no more tasks will
         *       be submitted (otherwise non-daemon pool threads can keep the JVM alive).
         * HOW: Instantiate `ExecutorService executor = Executors.newFixedThreadPool(5);`, submit `Runnable` tasks in a
         *      loop, log `Thread.currentThread().getId()`, and invoke `executor.shutdown()`.
         * REAL-WORLD USAGE: In CI/CD test suites, data sync workers, or webhook dispatchers, a fixed-size pool caps
         *                   concurrent load on target services, browsers, or databases while still running tasks in parallel.
         */
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 20; i++) {
            executor.submit(() -> {
                System.out.println(Thread.currentThread().getId());
            });
        }

        executor.shutdown();
    }
}