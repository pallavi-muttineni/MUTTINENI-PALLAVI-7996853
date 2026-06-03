import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class Exercise39 {

    public static void main(String[] args) {

        try {

            // Load class dynamically
            Class<?> cls =
                    Class.forName("Student");

            System.out.println("Class Name: "
                    + cls.getName());

            System.out.println("\nMethods:");

            Method[] methods =
                    cls.getDeclaredMethods();

            for (Method method : methods) {

                System.out.println(
                        "Method: "
                                + method.getName());

                Parameter[] params =
                        method.getParameters();

                for (Parameter p : params) {

                    System.out.println(
                            "Parameter Type: "
                                    + p.getType().getSimpleName());
                }
            }

            // Create object dynamically
            Object obj =
                    cls.getDeclaredConstructor()
                            .newInstance();

            // Invoke display()
            Method m =
                    cls.getDeclaredMethod(
                            "display");

            m.invoke(obj);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}