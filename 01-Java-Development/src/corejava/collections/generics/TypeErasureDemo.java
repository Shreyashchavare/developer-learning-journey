package corejava.collections.generics;

import java.util.ArrayList;
import java.util.List;

public class TypeErasureDemo {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();

        // At runtime, both share the exact same raw Class object
        System.out.println("Same runtime class? " + (stringList.getClass() == intList.getClass()));
    }
}
