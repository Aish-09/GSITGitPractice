package practice_Upgrade;
/*
 * ============================================================================
 * FULL PROGRAM DETAILS & WH QUESTIONS GUIDE (INTERVIEW-READY PLAIN ENGLISH)
 * ============================================================================
 *
 * WHAT is the concept of this program?
 * - Object Cleanup Hook ('Object.finalize()') & Garbage Collection Request
 *   ('System.gc()'): Before an object is reclaimed by the Java Garbage
 *   Collector (GC), the JVM may call its overridden 'protected void finalize()'
 *   method as a last chance to run cleanup code. Here, 'obj2' is created,
 *   set to 'null' so the object becomes eligible for garbage collection, and
 *   'System.gc()' is called as a hint/request to run garbage collection.
 * - Why 'finalize()' is Unpredictable (Crucial Interview Point): Calling
 *   'System.gc()' is only a suggestion to the JVM—GC is NOT guaranteed to run
 *   right away (or at all in a short program). Also, 'finalize()' runs on a
 *   special GC finalizer thread with no fixed timing, and in modern Java (Java 9+
 *   deprecated, Java 18+ deprecated for removal), 'finalize()' is discouraged
 *   because it delays memory reclamation and can accidentally keep objects
 *   alive ("object resurrection").
 * - Note on 'obj' in the screen code: 'String obj = new String();' creates a
 *   String object that is still referenced by variable 'obj', so it is NOT
 *   eligible for garbage collection when 'System.gc()' runs.
 *
 * WHY was/is it used?
 * - Historical Cleanup Before GC: Originally introduced in early Java so an
 *   object could release external/non-memory resources (like file handles,
 *   sockets, or native resources) if the developer forgot to close them
 *   explicitly before the object was garbage collected.
 * - Why Modern Java Replaces It: Waiting for an unpredictable GC cycle to
 *   free files or database connections can exhaust limited system resources.
 *   In interviews, explain that 'try-with-resources', explicit '.close()', or
 *   'java.lang.ref.Cleaner' are preferred over 'finalize()'.
 *
 * HOW is it used?
 * 1. Override 'protected void finalize()' inside your class with cleanup logic
 *    (note that in modern Java compilers, overriding 'finalize()' triggers a
 *    deprecation warning).
 * 2. Remove references to the object (e.g., set 'obj2 = null;' or let it go
 *    out of scope) so it becomes unreachable and eligible for GC.
 * 3. Optionally call 'System.gc()' to request garbage collection—keeping in
 *    mind that the JVM decides when (or whether) to actually execute GC.
 *
 * WHERE would this be implemented / encountered in real-world scenarios?
 * - Legacy Codebases & Maintenance: You will mostly see 'finalize()' in older
 *   Java 6/7/8 codebases, third-party libraries, or Java interview questions
 *   testing knowledge of object lifecycle and why 'finalize()' was deprecated.
 * - Resource Management Alternatives in Real Systems: Instead of relying on
 *   'finalize()' in production apps, file readers, database connections, and
 *   WebDriver/browser or network sessions use deterministic cleanup ('close()',
 *   'finally' blocks, or 'try-with-resources') so resources are freed right
 *   away rather than waiting for unpredictable GC.
 * ============================================================================
 */
public class Program10_Finalize {

    // Called by the JVM's garbage collector (if GC runs and reclaims this object)
    // before destroying the object. Deprecated in Java 9+ due to unpredictability.
    @Override
    protected void finalize() {
        // Prints when the GC actually invokes finalize() on an eligible object
        System.out.println("FINALIZE IS CALLED");
    }

    public static void main(String[] args) {
        // 1. Create an instance of Program10_Finalize on the heap
        Program10_Finalize obj2 = new Program10_Finalize();

        // 2. Create a String object referenced by 'obj' (remains reachable, not eligible for GC)
        String obj = new String();

        // 3. Drop the reference in 'obj2' so the Program10_Finalize instance becomes unreachable
        obj2 = null;

        // 4. Ask/suggest that the JVM run Garbage Collection (not guaranteed to run immediately)
        System.gc();

        // Kept commented just like in the shared screen code
//        System.out.println("hello");
    }
}