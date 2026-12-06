package modernjava.streams;
import java.util.List;

public class FilterExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 12, 8, 25, 3, 18);

        List<Integer> bigNumbers = numbers.stream()
                .filter(num -> num > 10)
                .toList();

        System.out.println(bigNumbers); // Output: [12, 25, 18]
    }
}
