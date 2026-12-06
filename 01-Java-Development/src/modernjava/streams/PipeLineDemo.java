package modernjava.streams;

import java.util.List;
import java.util.stream.Collectors;

public class PipeLineDemo {
    public static void main(String[] args) {
        List<String> names = List.of("Amit", "Sneha", "Rahul", "Ananya", "Vikram");

        List<String> result = names.stream()                     //1.Source
                .filter(name -> name.startsWith("A"))     //2. Intermediate
                .map(String::toUpperCase)                       //3. Intermediate
                .sorted()                                       //4. Intermediate
                .collect(Collectors.toList());                  //5. Terminal

        System.out.println(result);
    }
}
