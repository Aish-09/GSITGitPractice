package practice_Upgrade;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Method;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface gsit1 {
    String batchCode() default "Aug 2026";
}

class Demo1 {
    protected static String Demo1Id;

    @gsit1(batchCode = "Aug 2026")
    void printData() {
        // Executed dynamically via reflection when inspected at runtime.
    }
}

public class newannotation {
    public static void main(String[] args) {
        // LIVE RUNTIME WH ANSWERS (captured at actual execution time):
        Instant runStart = Instant.now();
        ZonedDateTime istTime = runStart.atZone(ZoneId.of("Asia/Kolkata"));
        String osUser = System.getProperty("user.name");
        String osName = System.getProperty("os.name");
        String jvmName = ManagementFactory.getRuntimeMXBean().getVmName();
        long pid = ProcessHandle.current().pid();
        String currentThreadName = Thread.currentThread().getName();

        Class<Demo1> obj = Demo1.class;
        Method[] methods = obj.getDeclaredMethods();

        for (Method method : methods) {
            gsit1 ann = method.getDeclaredAnnotation(gsit1.class);
            String batchTag = (ann != null) ? ann.batchCode() : "NONE";

            // WHO: Running as OS user `osUser` on thread `currentThreadName` (JVM: `jvmName`, PID `pid`).
            // WHAT: Inspecting method `method.getName()` with annotation `@gsit1(batchCode = batchTag)`.
            // WHEN: Captured live at `istTime` (epoch millis: `runStart.toEpochMilli()`), not from a static constant.
            // WHERE: Executing inside `osName` process (PID `pid`) on class `obj.getName()`.
            // WHY: Dynamically reads runtime metadata and live clock/process state instead of relying on stale comments.
            // HOW: Queries `Class.getDeclaredMethods()`, `Method.getDeclaredAnnotation(gsit1.class)`, `Instant.now()`, `ProcessHandle`, and `System.getProperty()`.
            System.out.println(
                "Method=" + method.getName() +
                " | batchCode=" + batchTag +
                " | WHO(user/thread)=" + osUser + "/" + currentThreadName +
                " | WHEN(IST)=" + istTime +
                " | WHERE(OS/PID)=" + osName + "/" + pid +
                " | JVM=" + jvmName
            );
        }
    }
}
