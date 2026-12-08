package corejava.collections.list;

import java.util.Stack;
import java.util.Vector;

public class LegacyListsDemo {
    public static void main(String[] args) {
        // 1. Vector (Synchronized, grows 2x)
        Vector<Integer> vector = new Vector<>(2);
        vector.add(10);
        vector.add(20);
        vector.add(30); // Capacity doubles from 2 to 4
        System.out.println("Vector Capacity: " + vector.capacity()); // 4

        // 2. Stack (LIFO)
        Stack<String> browserHistory = new Stack<>();
        browserHistory.push("google.com");
        browserHistory.push("github.com");
        browserHistory.push("stackoverflow.com");

        System.out.println("Top page (peek): " + browserHistory.peek()); // stackoverflow.com
        System.out.println("Back button (pop): " + browserHistory.pop()); // stackoverflow.com
        System.out.println("Current page: " + browserHistory.peek());     // github.com
    }
}
