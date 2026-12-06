package modernjava.streams;

import java.util.stream.Stream;

public class ReusabilityDemo {
    public static void main(String[] args) {
        Stream<String> stream  =  Stream.of("Java", "Spring", "Docker");

        // 1st consumption - Works fine
        stream.forEach(System.out::println);

        // 2nd consumption - Throws java.lang.IllegalStateException: stream has already been operated upon or closed
        long count = stream.count();
    }
}
