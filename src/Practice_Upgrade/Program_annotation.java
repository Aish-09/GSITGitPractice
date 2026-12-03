package practice_Upgrade;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface gsit {
    String batchCode() default "2026";
}

class Demo {
    protected static String demoId;

    @gsit(batchCode = "Aug 2026")
    void printData() {
        // System.out.println(batchCode);
    }
}

public class Program_annotation {
    public static void main(String[] args) throws NoSuchMethodException, SecurityException {
        Class<Demo> obj = Demo.class;
        Method[] methods = obj.getDeclaredMethods();
        for (Method method : methods) {
            System.out.print(method.getName() + " ");
            gsit ann = method.getDeclaredAnnotation(gsit.class);
            System.out.println(ann.batchCode());
        }
    }
}