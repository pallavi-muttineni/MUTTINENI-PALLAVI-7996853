import java.util.concurrent.*;

public class Exercise41 {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        Callable<String> task1 = () -> {
            return "Task 1 Completed";
        };

        Callable<String> task2 = () -> {
            return "Task 2 Completed";
        };

        Callable<String> task3 = () -> {
            return "Task 3 Completed";
        };

        try {

            Future<String> future1 =
                    executor.submit(task1);

            Future<String> future2 =
                    executor.submit(task2);

            Future<String> future3 =
                    executor.submit(task3);

            System.out.println(future1.get());
            System.out.println(future2.get());
            System.out.println(future3.get());

        } catch (Exception e) {
            e.printStackTrace();
        }

        executor.shutdown();
    }
}