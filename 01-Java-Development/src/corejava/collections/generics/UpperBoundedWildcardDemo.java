package corejava.collections.generics;

import java.util.Arrays;
import java.util.List;

public class UpperBoundedWildcardDemo {
    public static double sumNumbers(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        // list.add(10); // Compile error: cannot add to ? extends Number
        return total;
    }

    public static void main(String[] args) {
        List<Integer> ints = Arrays.asList(10, 20, 30);
        List<Double> doubles = Arrays.asList(2.5, 3.5);

        System.out.println("Int sum: " + sumNumbers(ints));
        System.out.println("Double sum: " + sumNumbers(doubles));
    }
}
