package corejava.collections.generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PecsDemo {
    // src produces T items (extends); dest consumes T items (super)
    public static <T> void copyElements(List<? super T> dest, List<? extends T> src) {
        for (T item : src) {
            dest.add(item);
        }
    }

    public static void main(String[] args) {
        List<Integer> sourceInts = Arrays.asList(1, 2, 3);
        List<Number> destinationNums = new ArrayList<>();

        copyElements(destinationNums, sourceInts);
        System.out.println("Copied to Number list: " + destinationNums);
    }
}
