package modernjava.streams;

import java.util.List;

public class MapExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4);

        List<Integer> doubled = numbers.stream()
                .map(num -> num * 2)
                .toList();

        System.out.println(doubled); // Output: [2, 4, 6, 8]
    }
}
