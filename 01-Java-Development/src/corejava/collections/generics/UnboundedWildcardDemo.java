package corejava.collections.generics;

import java.util.Arrays;
import java.util.List;

public class UnboundedWildcardDemo {
    public static void printCollectionInfo(List<?> list) {
        System.out.println("Size: " + list.size() + " | Items: " + list);
    }

    public static void main(String[] args) {
        printCollectionInfo(Arrays.asList("A", "B", "C"));
        printCollectionInfo(Arrays.asList(1, 2));
    }
}
