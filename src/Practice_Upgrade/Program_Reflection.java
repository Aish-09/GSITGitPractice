package practice_Upgrade;

//WHO: Java engineers inspecting runtime class structure, annotations, or metadata dynamically.
//WHAT: Imports `Field` (representing a class/instance field) and `Modifier` (decoding access/non-access modifiers like `public`, `static`, `final`).
//WHEN: Needed whenever code inspects or manipulates fields or checks modifier bitmasks via Java Reflection.
//WHERE: Top of `Program_Reflection.java`, right after the `package day14;` declaration.
//WHY: Avoids writing full qualified names (`java.lang.reflect.Field`) repeatedly throughout the file.
//HOW: Uses `import` statements from the `java.lang.reflect` package.
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

//WHO: Authors creating a sample domain/helper class to inspect with reflection.
//WHAT: Package-private helper class `Practice` containing two fields: `public static int code;` and `final String name="hello";`.
//WHEN: Defined when setting up a target type whose declared fields will be queried at runtime.
//WHY: Provides concrete fields with different modifiers (`public static` vs. instance `final`) to observe how `Modifier.toString(...)` formats them.
//HOW: Declares `class Practice` with `code` (uninitialized `int`, defaulting to `0`) and `name` (initialized to `"hello"`).
class Practice {
 public static int code;
 final String name = "hello";
}

//WHO: Java developers and QA/SDET engineers learning runtime introspection in Java.
//WHAT: Public entry-point class `Program_Reflection` containing the `main` method.
//WHEN: Executed to inspect `Practice`'s declared fields and print their modifiers and names to standard output.
//WHERE: `src/day14/Program_Reflection.java` in the Eclipse workspace (`growskillit`).
//WHY: Demonstrates how reflection reads class metadata at runtime rather than relying only on compile-time type references.
//HOW: Obtains `Practice.class`, retrieves `Field[]` via `getDeclaredFields()`, and loops through each `Field` to print its modifiers and name.
public class Program_Reflection {

 // WHO: The JVM runtime launcher.
 // WHAT: Standard `main` entry method that runs the reflection inspection logic.
 // WHEN: Invoked automatically when running `Program_Reflection` as a Java Application.
 // WHERE: Inside `public class Program_Reflection`.
 // WHY: Provides the starting execution point for standalone Java programs.
 // HOW: Uses `public static void main(String[] args)` signature and executes statements sequentially.
 public static void main(String[] args) {
     // WHO: The developer writing the reflection lookup.
     // WHAT: Obtains the `Class<Practice>` runtime metadata object and an array of all fields declared directly on `Practice`.
     // WHEN: Performed before iterating over individual `Field` objects.
     // WHERE: Inside `main` in `Program_Reflection.java`.
     // WHY: `getDeclaredFields()` returns every field declared in `Practice` itself (`code` and `name`), regardless of `public`/package/default visibility.
     // HOW: Uses the `.class` literal (`Practice.class`) and calls `obj.getDeclaredFields()`.
     Class<Practice> obj = Practice.class;
     Field[] fields = obj.getDeclaredFields();

     // WHO: The developer printing field metadata to the console.
     // WHAT: Enhanced `for` loop iterating over each `Field` in `fields`, decoding its modifiers into text, and printing modifiers + field name.
     // WHEN: Runs once per declared field found on `Practice` (`code`, then `name`).
     // WHERE: Inside `main` right after `Field[] fields = obj.getDeclaredFields();`.
     // WHY: `field.getModifiers()` returns an `int` bitmask—`Modifier.toString(modifier)` converts that bitmask into human-readable keywords (`"public static"`, `"final"`).
     // HOW: Reads `int modifier = field.getModifiers();`, formats it with `Modifier.toString(modifier)`, prints it with a trailing space, and prints `field.getName()` on the next line.
     for (Field field : fields) {
         int modifier = field.getModifiers();
         System.out.print(Modifier.toString(modifier) + " ");
         System.out.println(field.getName());
     }
 }
}
