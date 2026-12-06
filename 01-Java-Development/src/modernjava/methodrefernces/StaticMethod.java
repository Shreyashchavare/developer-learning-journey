package modernjava.methodrefernces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StaticMethod {
    public static void main(String[] args) {
        List<String> numbers = Arrays.asList("10", "20", "30");

        //Lambda
        numbers.stream().map(s -> Integer.parseInt(s)).forEach(System.out::println);

        //Method Reference ( static)
        numbers.stream().map(Integer::parseInt).forEach(System.out::println);
    }
}
