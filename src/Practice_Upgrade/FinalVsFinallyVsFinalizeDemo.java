package practice_Upgrade;

/*
 * ============================================================================
 *  'final' vs 'finally' vs 'finalize' (AND GC ELIGIBILITY)
 * ============================================================================
 *
 * 1. 'final' (Keyword / Modifier):
 *    - WHAT: Prevents reassignment on variables/references, overriding on methods,
 *      or subclassing on classes.
 *    - WHY: Protects constants, critical behavior, and immutable structures from
 *      accidental modification.
 *    - HOW: Mark a field/variable, method, or class with 'final'.
 *    - WHERE: Constants (e.g., timeouts, base URLs, retry counts) and helper/
 *      utility classes that should not be extended.
 *
 * 2. 'finally' (Exception-Handling Block):
 *    - WHAT: A block attached to 'try' (and optional 'catch') that runs
 *      deterministically whether an exception occurs or not (except JVM exit/crash).
 *    - WHY: Guarantees cleanup code runs even when an error or test failure happens.
 *    - HOW: Place cleanup logic inside 'finally { ... }' after 'try' / 'catch'.
 *    - WHERE: Closing streams/connections or tearing down test resources reliably.
 *
 * 3. 'finalize()' (Method in java.lang.Object — Deprecated since Java 9):
 *    - WHAT: Legacy hook invoked by the Garbage Collector before reclaiming an
 *      unreachable object; setting 's1 = null' only makes the object ELIGIBLE
 *      for GC, it does NOT immediately free memory or guarantee finalize() runs.
 *    - WHY: Historically used as a fallback cleanup hook; deprecated because GC
 *      timing is unpredictable and slows/complicates memory management.
 *    - HOW: Avoid in new code—prefer 'finally', try-with-resources, or explicit
 *      cleanup methods instead.
 *    - WHERE: Encountered in legacy Java codebases and technical interviews.
 * ============================================================================
 */
public class FinalVsFinallyVsFinalizeDemo {

    // 'final' variable: reference/value cannot be reassigned after initialization
    private static final int MAX_RETRIES = 3;

    // Helper class matching the "Eligible for GC" snippet shown on screen
    static class Student {
        final String name;

        Student(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        // Creates a Student object on the heap and points reference 's1' to it
        Student s1 = new Student("Asha");

        try {
            System.out.println("Student name: " + s1.name + ", Max retries: " + MAX_RETRIES);

            // Setting 's1 = null' removes this reference so the Student object
            // becomes ELIGIBLE for Garbage Collection (assuming no other references exist)
            s1 = null;
        } catch (Exception e) {
            System.out.println("Handled exception: " + e.getMessage());
        } finally {
            // 'finally' runs deterministically after try/catch finishes
            System.out.println("Finally block executed: cleanup runs reliably here.");
        }
    }
}