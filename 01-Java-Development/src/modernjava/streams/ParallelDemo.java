package modernjava.streams;

import java.util.Arrays;
import java.util.List;

public class ParallelDemo {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Sequential: ");
        numbers.stream().forEach(n -> System.out.println(n + " - " + Thread.currentThread().getName()));

        System.out.println("Parallel: ");
        numbers.parallelStream().forEach(n -> System.out.println(n + " - " + Thread.currentThread().getName()));
    }
}
