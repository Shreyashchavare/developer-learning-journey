package corejava.collections.list;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Compile Code");
        tasks.add("Run Tests");

        // Deque methods: O(1) pointer updates at head and tail
        tasks.addFirst("Pull Latest Git");
        tasks.addLast("Deploy Build");

        System.out.println("Task Queue: " + tasks);
        System.out.println("Next Task: " + tasks.peekFirst()); // Pull Latest Git
        tasks.removeLast(); // Removes "Deploy Build"
    }
}