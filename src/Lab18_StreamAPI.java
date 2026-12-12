import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lab18_StreamAPI {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 10, 3, 7, 10, 1);

        System.out.println("Even numbers: " +
                numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()));

        System.out.println("Squares: " +
                numbers.stream().map(n -> n * n).collect(Collectors.toList()));

        System.out.println("Distinct sorted numbers: " +
                numbers.stream().distinct().sorted().collect(Collectors.toList()));

        System.out.println("First four numbers: " +
                numbers.stream().limit(4).collect(Collectors.toList()));

        System.out.println("After skipping three numbers: " +
                numbers.stream().skip(3).collect(Collectors.toList()));

        System.out.println("Total count: " + numbers.stream().count());
        System.out.println("Minimum: " + numbers.stream().min(Integer::compareTo).get());
        System.out.println("Maximum: " + numbers.stream().max(Integer::compareTo).get());
        System.out.println("First number: " + numbers.stream().findFirst().get());
        System.out.println("Any number greater than 9: " + numbers.stream().anyMatch(n -> n > 9));
        System.out.println("Sum using reduce: " + numbers.stream().reduce(0, Integer::sum));

        int loopSum = 0;
        for (int number : numbers) {
            loopSum = loopSum + number;
        }
        System.out.println("Sum using normal loop: " + loopSum);
    }
}
