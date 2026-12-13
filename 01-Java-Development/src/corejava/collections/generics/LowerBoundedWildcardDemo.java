package corejava.collections.generics;

import java.util.ArrayList;
import java.util.List;

public class LowerBoundedWildcardDemo {
    public static void addDefaultIds(List<? super Integer> list) {
        list.add(1001);
        list.add(1002);
        // Integer val = list.get(0); // Compile error: read type is Object
    }

    public static void main(String[] args) {
        List<Number> numberList = new ArrayList<>();
        List<Object> objectList = new ArrayList<>();

        addDefaultIds(numberList);
        addDefaultIds(objectList);

        System.out.println("Number list: " + numberList);
        System.out.println("Object list: " + objectList);
    }
}
