package modernjava.methodrefernces;

import java.util.Arrays;
import java.util.List;

public class InstanceMethodOfArbitaryObject {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Hello", "world", "Shreyash", "chavare");
        //Lambda: s1 is arbitrary object, s2 is argument
        names.sort((s1, s2) -> s1.compareToIgnoreCase(s2));

        //Method reference (Arbitrary Object)
        names.sort(String::compareToIgnoreCase);

    }
}
