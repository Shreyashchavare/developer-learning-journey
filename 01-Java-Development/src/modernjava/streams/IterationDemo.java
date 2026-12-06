package modernjava.streams;

import java.util.List;

public class IterationDemo {
    public static void main(String[] args) {
        List<String> items = List.of("Laptop", "Mouse", "Keyboard", "Tablet", "CPU", "Monitor");

        System.out.println("Imperative iteration: ");
        // External Iteration (Imperative)
                for (String item : items) {
                    System.out.println(item);
                }
        System.out.println("\nDeclarative iteration: ");
        // Internal Iteration (Declarative)
                items.stream().forEach(System.out::println);
    }
}
