package modernjava.streams;

import java.util.List;

public class ReduceExample {
    public static void main(String[] args) {
        List<Integer> prices = List.of(10, 20, 30, 40);

        // '0' is the starting value, 'Integer::sum' adds each price to the total
        int grandTotal = prices.stream()
                .reduce(0, (total, price) -> total + price);
        // Note: You can also write .reduce(0, Integer::sum);

        System.out.println(grandTotal); // Output: 100
    }
}
