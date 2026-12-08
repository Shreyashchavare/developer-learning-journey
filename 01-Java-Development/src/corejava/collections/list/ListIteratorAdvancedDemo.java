package corejava.collections.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorAdvancedDemo {
    public static void main(String[] args) {
        List<String> steps = new ArrayList<>(Arrays.asList("Step 1", "Step 3"));

        // Start cursor at index 1 (right before "Step 3")
        ListIterator<String> it = steps.listIterator(1);
        it.add("Step 2"); // Inserts at cursor position and advances cursor past "Step 2"

        System.out.println("Forward next: " + it.next()); // "Step 3"
        System.out.println("Full List: " + steps);        // [Step 1, Step 2, Step 3]
    }
}
