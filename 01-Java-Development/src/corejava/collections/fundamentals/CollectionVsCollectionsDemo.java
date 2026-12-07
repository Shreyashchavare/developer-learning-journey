package corejava.collections.fundamentals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionVsCollectionsDemo {
    public static void main(String[] args) {
        // List is a subinterface of collection
        List<Integer> scores = new ArrayList<>();
        scores.add(85);
        scores.add(90);
        scores.add(92);

        //Using Collections (Utility Class) static methods
        Collections.sort(scores);
        System.out.println("Sorted: " + scores); // [85, 90, 92]
        System.out.println("Max Score: " + Collections.max(scores)); // 92

    }
}
