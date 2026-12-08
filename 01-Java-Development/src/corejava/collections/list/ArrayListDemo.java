package corejava.collections.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(5);
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Pune"); // Duplicates allowed
        cities.add(1, "Nagpur"); // Inserts at index 1, shifts "Mumbai" & "Pune" right

        System.out.println("Cities: " + cities); // [Pune, Nagpur, Mumbai, Pune]
        System.out.println("Index 2: " + cities.get(2)); // Fast O(1) random access: Mumbai
    }
}

