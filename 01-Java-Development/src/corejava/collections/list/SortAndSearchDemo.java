package corejava.collections.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortAndSearchDemo {
    public static void main(String[] args) {
        List<String> frameworks = new ArrayList<>(Arrays.asList("Spring", "Hibernate", "Quarkus", "Micronaut"));

        // 1. Natural Alphabetical Sort
        Collections.sort(frameworks);
        System.out.println("Alphabetical: " + frameworks); // [Hibernate, Micronaut, Quarkus, Spring]

        // 2. Binary Search (Must be sorted first!)
        int index = Collections.binarySearch(frameworks, "Quarkus");
        System.out.println("Quarkus found at index: " + index); // 2

        // 3. Custom Sort using Comparator (By string length, descending)
        frameworks.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println("By Length Desc: " + frameworks); // [Hibernate, Micronaut, Quarkus, Spring]
    }
}
