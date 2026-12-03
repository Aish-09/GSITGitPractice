// WHAT: Declares the 'practice' package so this singleton practice class lives alongside your other practice code.
// WHY: Named packages prevent default-package issues and keep practice examples structured cleanly.
// WHEN: Use whenever creating classes outside quick throwaway experiments.
// HOW: Put 'package practice;' as the first non-comment statement and place the file under src/practice/.
package practice_Upgrade;

// WHAT: Implements a clean Singleton class holding shared school configuration state.
// WHY: Restricts instantiation to a single controlled instance with a clear global access point instead of scattering unguarded static fields.
// WHEN: Use when exactly one shared instance is needed across callers (such as configuration or shared test context), while keeping global state minimal.
// HOW: Use a private constructor, a private static instance reference, and a public static getInstance() method.
class SchoolRegistrySingleton {

    // WHAT: Holds the single shared instance of SchoolRegistrySingleton.
    // WHY: Storing the reference as private static keeps the instance scoped to the class and accessible via a controlled accessor.
    // WHEN: Used whenever implementing classic lazy or eager singleton access in Java.
    // HOW: Declare 'private static SchoolRegistrySingleton instance;' and initialize it lazily or eagerly.
    private static SchoolRegistrySingleton instance;

    // WHAT: Stores the shared school name state on the singleton instance.
    // WHY: Instance state on a singleton object lets callers read or update shared state through object methods.
    // WHEN: Needed when the single instance manages configuration or shared data.
    // HOW: Declare 'private String schoolName;' and expose controlled getter/setter methods.
    private String schoolName;

    // WHAT: Private constructor blocking external instantiation via 'new SchoolRegistrySingleton()'.
    // WHY: Prevents accidental creation of multiple separate instances from outside the class.
    // WHEN: Always required in a standard Singleton class.
    // HOW: Mark the constructor 'private'.
    private SchoolRegistrySingleton() {
    }

    // WHAT: Returns the single shared SchoolRegistrySingleton instance, creating it on first use.
    // WHY: Provides a single controlled entry point so every caller receives the same instance.
    // WHEN: Called whenever code needs access to the shared singleton object.
    // HOW: Check 'if (instance == null)' and instantiate once before returning 'instance'.
    public static SchoolRegistrySingleton getInstance() {
        if (instance == null) {
            instance = new SchoolRegistrySingleton();
        }
        return instance;
    }

    // WHAT: Updates the school name on the singleton instance.
    // WHY: Centralizes state updates on the single instance rather than mutating raw fields directly.
    // WHEN: Called when setting or changing the active school name.
    // HOW: Assign the passed 'name' parameter to 'this.schoolName'.
    public void setSchoolName(String name) {
        this.schoolName = name;
    }

    // WHAT: Retrieves the current school name stored on the singleton instance.
    // WHY: Gives callers a clean read method for the current state.
    // WHEN: Called whenever inspecting the active school name.
    // HOW: Return 'this.schoolName'.
    public String getSchoolName() {
        return this.schoolName;
    }
}

// WHAT: Main class demonstrating single-instance identity and state updates on SchoolRegistrySingleton.
// WHY: Shows the difference between comparing two singleton object references (ref1 == ref2) and comparing string values.
// WHEN: Run in Eclipse/IDE or terminal to verify singleton behavior.
// HOW: Fetch the instance twice via getInstance(), update the school name, and compare references.
public class SingletonPractice {

    // WHAT: Entry point executing the singleton verification steps.
    // WHY: Lets you observe singleton object identity and updated state in one run.
    // WHEN: Executed directly as a standalone Java program.
    // HOW: Declare 'public static void main(String[] args)'.
    public static void main(String[] args) {
        // WHAT: Retrieves the singleton instance twice into two reference variables.
        // WHY: Lets us prove both variables point to the exact same object in heap memory.
        // WHEN: Testing whether a class truly enforces a single instance.
        // HOW: Call SchoolRegistrySingleton.getInstance() for both firstRef and secondRef.
        SchoolRegistrySingleton firstRef = SchoolRegistrySingleton.getInstance();
        SchoolRegistrySingleton secondRef = SchoolRegistrySingleton.getInstance();

        // WHAT: Sets the school name to "ABC School" through firstRef.
        // WHY: Populates initial state on the single shared instance.
        // WHEN: Before reading or updating the school name.
        // HOW: Call firstRef.setSchoolName("ABC School").
        firstRef.setSchoolName("ABC School");
        System.out.println("Initial school via secondRef: " + secondRef.getSchoolName());

        // WHAT: Updates the school name to "MNO School" through secondRef.
        // WHY: Demonstrates that mutating via secondRef changes what firstRef sees because they are the same object.
        // WHEN: Testing shared mutable state across references.
        // HOW: Call secondRef.setSchoolName("MNO School").
        secondRef.setSchoolName("MNO School");
        System.out.println("Updated school via firstRef: " + firstRef.getSchoolName());

        // WHAT: Compares whether firstRef and secondRef point to the exact same singleton object in memory.
        // WHY: Reference equality ('==') on singleton instances verifies single-instance identity, unlike '==' on Strings.
        // WHEN: Validating singleton behavior in practice code or unit checks.
        // HOW: Evaluate 'firstRef == secondRef' and print the result.
        if (firstRef == secondRef) {
            System.out.println("Same singleton instance");
        }
    }
}