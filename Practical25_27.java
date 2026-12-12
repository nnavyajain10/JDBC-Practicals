
package jdbcpracticals;

import java.util.concurrent.*;

public class Practical25_27 {

    public static void main(String[] args) throws Exception {

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        // Factorial Task
        Callable<Integer> factorial = () -> {
            int fact = 1;
            for (int i = 1; i <= 5; i++) {
                fact = fact * i;
            }
            return fact;
        };

        // Square Task
        Callable<Integer> square = () -> {
            return 6 * 6;
        };

        // Sum Task
        Callable<Integer> sum = () -> {
            int total = 0;
            for (int i = 1; i <= 5; i++) {
                total = total + i;
            }
            return total;
        };

        Future<Integer> f1 = executor.submit(factorial);
        Future<Integer> f2 = executor.submit(square);
        Future<Integer> f3 = executor.submit(sum);

        System.out.println("Factorial: " + f1.get());
        System.out.println("Square: " + f2.get());
        System.out.println("Sum: " + f3.get());

        executor.shutdown();

        // Scheduled Executor Service
        ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

        scheduler.schedule(() -> {
            System.out.println("Scheduled Task Executed!");
        }, 3, TimeUnit.SECONDS);

        scheduler.shutdown();
    }
}
