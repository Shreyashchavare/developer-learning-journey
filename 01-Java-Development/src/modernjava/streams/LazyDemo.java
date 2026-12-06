package modernjava.streams;

import java.util.Arrays;
import java.util.List;

public class LazyDemo {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        var unexecutedStream = numbers.stream().
                filter(n -> {
                    System.out.println("Filtering: " + n);
                    return n % 2 == 0;
                });
        System.out.println("--- Invoking terminal operation ---");

        int firstEven = unexecutedStream.findFirst().orElse(-1);
        System.out.println("First even: " + firstEven);
    }
}
