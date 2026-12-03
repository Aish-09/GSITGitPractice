package practice_Upgrade;

import java.util.Arrays;
import java.util.List;

// WHO: Authors of generic utility/model classes (and automated test/framework authors) who need type reuse without duplicating code per type.
// WHAT: A generic container class parameterized by type variable <T> that holds a single typed value.
// WHEN: Used when creating reusable data wrappers, DTOs, or page/test objects that work across multiple reference types (String, Integer, custom models).
// WHERE: Defined in Program_Generics.java inside src/day10/Program_Generics.java in Eclipse.
// WHY: Replaces object/Object-based holding with compile-time type checking so callers don't write separate StringUser, IntegerUser, etc. classes.
// HOW: Declares <T> on the class, stores `value` as type T, and exposes typed getter/setter methods (`T getValue()`, `void setValue(T value)`).
class TestUser<T> {
    T value;

    T getValue() {
        return this.value;
    }

    void setValue(T value) {
        this.value = value;
    }
}

// WHO: Library/helper developers writing generic methods that extract elements from collections.
// WHAT: A generic class <T> with a method `getFirstData` intended to return the first element of a list as type T.
// WHEN: Called when retrieving a leading element from a list—though in practice a generic method `<R> R getFirstData(List<R> list)` is safer than tying it to class <T>.
// WHERE: Located in Program_Generics.java right after `TestUser<T>`.
// WHY: Demonstrates generic return types and wildcards (`List<?>`), while exposing a real hazard: `List<?>` is a wildcard of unknown type, and `(T) list.get(0)` causes an unchecked cast warning and potential `ClassCastException` at runtime if types don't match.
// HOW: Uses `List<?>` to accept lists of any element type, reads index `0` via `list.get(0)`, and casts the result to `(T)` (at compile time, type erasure removes `<T>` and checks the cast against `Object` or the erased bound).
class Data<T> {
    T getFirstData(List<?> list) {
        // Safer alternative when T is known/bounded: `<E> E getFirstData(List<E> list)` returns `list.get(0)` with no unchecked cast.
        @SuppressWarnings("unchecked")
        T first = (T) list.get(0);
        return first;
    }
}

// WHO: Java developers and QA/automation engineers learning Java Generics before applying them in Selenium/Playwright/API test frameworks.
// WHAT: Entry-point class containing `main` that exercises `TestUser<String>` and `Data<Integer>`.
// WHEN: Executed when running `Program_Generics` as a Java Application in Eclipse.
// WHERE: `src/day10/Program_Generics.java` in `eclipse-workspace2 - growskillit_july`.
// WHY: Verifies basic generic instantiation, type inference (`<>` diamond operator), and passing a list created via `Arrays.asList(...)` into a generic helper.
// HOW: Instantiates `TestUser<String>`, sets `"Rahul"`, prints it; instantiates `Data<Integer>`, passes `Arrays.asList(10, 20, 30)`, and prints `10`.
public class Program_Generics {
    public static void main(String[] args) {
        TestUser<String> user = new TestUser<>();
        user.setValue("Rahul");
        System.out.println(user.getValue());

        Data<Integer> data = new Data<>();
        System.out.println(data.getFirstData(Arrays.asList(10, 20, 30)));
    }
}