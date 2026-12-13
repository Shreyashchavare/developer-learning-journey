package corejava.collections.queuedeque;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class QueueAndDequeDemo {
    //Helper Class for priority based processing

    static class SupportTicket{
        private final String issue;
        private final int severity;// 1 = Critical, 2 = High, 3 = Low
        public SupportTicket(String issue, int severity) {
            this.issue = issue;
            this.severity = severity;
        }
        private  int getSeverity(){
            return severity;
        }

        @Override
        public String toString() {
            return "[P" +severity+": "+issue+"]";
        }
    }

    //Queue, LinkedList as Queue
    public static void basicQueueAndLinkedListDemo(){
        System.out.println("=== 1. Queue Interface and LinkedList Demo ===");
        Queue<String> pribtQueue = new LinkedList<>();
        // offer(): offer adds element without throwing IllegalStateException
        pribtQueue.offer("Document_A.pdf");
        pribtQueue.offer("Invoice_B.pdf");
        pribtQueue.offer("Report_A.pdf");

        System.out.println("Initial Queue: " +pribtQueue);
        System.out.println("Head Element: " +pribtQueue.peek());
        System.out.println("Processed (poll): " +pribtQueue.poll());
        System.out.println("Remaining Queue: " +pribtQueue);
        System.out.println();
    }

    // Dequeue Interface, ArrayDequeue, FIFO vs LIFO
    public static void demonstrateFifoAndLifoWithArrayDequeDemo(){
        System.out.println("=== 2. Deque & ArrayDeque (FIFO and LIFO) Demo ===");

        // Using ArrayDeque as a FIFO queue
        Deque<String> customerLine = new ArrayDeque<>();
        customerLine.offerLast("Customer 1");
        customerLine.offerLast("Customer 2");
        customerLine.offerLast("Customer 3");
        System.out.println("FIFO Serve First: " + customerLine.peekFirst());

        // Using ArrayDeque as a LIFO Stack (Preferred over legacy java.util.stack )
        Deque<String> browserHistory = new ArrayDeque<>();
        browserHistory.push("google.com");
        browserHistory.push("github.com");
        browserHistory.push("leetcode.com");

        System.out.println("Current Page (peek):" + browserHistory.peek());
        System.out.println("Back BUtton (pop) : " + browserHistory.pop());
        System.out.println("Now viewing : " + browserHistory.peek());
        System.out.println();
    }

    // PriorityQueue & PriorityBased Processing
    public static void demonstratePriorityProcessingDemo(){
        System.out.println("=== 3. PriorityQueue & Priority Processing Demo ===");

        //natural Ordering (Min - Heap: smallest integer comes out first)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(30);

        System.out.println("Min- Heap poll order: ");
        while (!minHeap.isEmpty()){
            System.out.println(minHeap.poll() + " ");
        }

        System.out.println();

        // Custom comparator ordering business objects
        PriorityQueue<SupportTicket> ticketPriorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(SupportTicket::getSeverity)
        );

        ticketPriorityQueue.offer(new SupportTicket("UI Typo", 3));
        ticketPriorityQueue.offer(new SupportTicket("Database down", 1));
        ticketPriorityQueue.offer(new SupportTicket("Slow login", 2));

        System.out.println("Processing tickets by severity: ");
        while (!ticketPriorityQueue.isEmpty()){
            System.out.println(" -> Resolving " + ticketPriorityQueue.poll());
        }
        System.out.println();
    }

    // BlockingQueue Introduction (Bounded - Producer Consumer)
    public static void demonstrateBlockingQueueDemo() throws InterruptedException {
        System.out.println("=== 4. BlockingQueue Introduction ===");

        //Fixed capacity of 2
        BlockingQueue<String> blockingQueue = new ArrayBlockingQueue<>(2);

        // Producer adding tasks
        blockingQueue.offer("Task - 1");
        blockingQueue.offer("Task - 2");
        System.out.println("Buffer Full : " + blockingQueue);

        //offer() with no timeout returns false immediately because capacity is 2
        boolean added = blockingQueue.offer("Task-3");
        System.out.println("Could add Task-3 without waiting? " + added);

        // Consumer taking a task frees up space
        String taken = blockingQueue.take();
        System.out.println("Consumer took: " + taken);

        // Now Task-3 can be inserted
        blockingQueue.put("Task-3");
        System.out.println("Updated Buffer: " + blockingQueue);
    }

    public static void main(String[] args) throws InterruptedException {
        demonstrateFifoAndLifoWithArrayDequeDemo();
        demonstratePriorityProcessingDemo();
        demonstrateBlockingQueueDemo();
        demonstrateFifoAndLifoWithArrayDequeDemo();
    }
}
