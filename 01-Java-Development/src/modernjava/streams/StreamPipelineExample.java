package modernjava.streams;

import java.util.List;

public class StreamPipelineExample {

    // Simple record to represent an Order (Java 16+)
    record Order(int id, double amount, String status) {}

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(1, 100.0, "completed"),
                new Order(2, 50.0, "cancelled"),
                new Order(3, 200.0, "completed")
        );

        double totalRevenue = orders.stream()
                .filter(order -> order.status().equals("completed")) // 1. Keep completed [100.0, 200.0]
                .map(order -> order.amount() * 1.10)                 // 2. Add 10% tax [110.0, 220.0]
                .reduce(0.0, Double::sum);                           // 3. Sum them up -> 330.0

        System.out.println(totalRevenue); // Output: 330.0
    }
}
