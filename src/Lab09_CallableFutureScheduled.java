import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Lab09_CallableFutureScheduled {
    public static void main(String[] args) throws Exception {
        ExecutorService service = Executors.newFixedThreadPool(3);

        Callable<Integer> factorialTask = () -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) {
                result = result * i;
            }
            return result;
        };

        Callable<Integer> squareTask = () -> 12 * 12;

        Callable<Integer> sumTask = () -> {
            int sum = 0;
            for (int i = 1; i <= 10; i++) {
                sum = sum + i;
            }
            return sum;
        };

        Future<Integer> factorial = service.submit(factorialTask);
        Future<Integer> square = service.submit(squareTask);
        Future<Integer> sum = service.submit(sumTask);

        System.out.println("Factorial of 5: " + factorial.get());
        System.out.println("Square of 12: " + square.get());
        System.out.println("Sum from 1 to 10: " + sum.get());

        service.shutdown();

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.schedule(() -> {
            System.out.println("Scheduled task executed after 2 seconds.");
        }, 2, TimeUnit.SECONDS);

        scheduler.shutdown();
        scheduler.awaitTermination(5, TimeUnit.SECONDS);
    }
}
