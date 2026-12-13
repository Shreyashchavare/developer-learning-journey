package corejava.collections.advanced;

import java.util.*;
import java.util.concurrent.*;

public class AdvancedCollectionsDemo {
    public static void main(String[] args) throws InterruptedException {
        demoCollectionsUtility();
        demoSynchronizedCollections();
        demoConcurrentHashMap();
        demoCopyOnWrite();
        demoBlockingQueue();
        demoConcurrentSkipList();
        demoWeaklyConsistentIterator();
    }

    //    Collections Utility Class
    private static void demoCollectionsUtility() {
        System.out.println("=== 1. Collections Utility Class ===");
        List<Integer> numbers = new ArrayList<>(Arrays.asList(40, 10, 30, 20, 10));

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        int idx = Collections.binarySearch(numbers, 30);
        System.out.println("Index of 30: " + idx);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        System.out.println("Max: " + Collections.max(numbers) + ", Frequency of 10: " + Collections.frequency(numbers, 10));
        System.out.println();
    }

    // 2. Synchronized Collections
    private static void demoSynchronizedCollections() throws InterruptedException {
        System.out.println("=== 2. Synchronized Collections ===");
        List<String> syncList = Collections.synchronizedList(new ArrayList<>());

        Runnable writer = () -> {
            for (int i = 1; i <= 3; i++) {
                syncList.add(Thread.currentThread().getName() + "-Item" + i);
            }
        };

        Thread t1 = new Thread(writer, "T1");
        Thread t2 = new Thread(writer, "T2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // Manual synchronization is REQUIRED when iterating over synchronized collections
        synchronized (syncList) {
            System.out.println("Synchronized List contents: " + syncList);
        }
        System.out.println();
    }

    // 3. ConcurrentHashMap
    // 3. ConcurrentHashMap
    private static void demoConcurrentHashMap() throws InterruptedException {
        System.out.println("=== 3. ConcurrentHashMap ===");
        ConcurrentHashMap<String, Integer> wordCount = new ConcurrentHashMap<>();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                // Atomic update without external locking
                wordCount.merge("java", 1, Integer::sum);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Atomic count for 'java' (Expected 2000): " + wordCount.get("java"));
        System.out.println();
    }

    // 4 & 5. CopyOnWriteArrayList and CopyOnWriteArraySet
    private static void demoCopyOnWrite() {
        System.out.println("=== 4 & 5. CopyOnWriteArrayList & CopyOnWriteArraySet ===");
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>(Arrays.asList("ConfigA", "ConfigB"));
        CopyOnWriteArraySet<String> cowSet = new CopyOnWriteArraySet<>(Arrays.asList("Listener1", "Listener2", "Listener1"));

        // Modifying while iterating does NOT throw ConcurrentModificationException
        for (String item : cowList) {
            if ("ConfigA".equals(item)) {
                cowList.add("ConfigC"); // Writes to a cloned underlying array
            }
        }

        System.out.println("COW List after safe modification during iteration: " + cowList);
        System.out.println("COW Set (unique elements): " + cowSet);
        System.out.println();
    }

    // 6. BlockingQueue Implementations (Producer-Consumer)
    private static void demoBlockingQueue() throws InterruptedException {
        System.out.println("=== 6. BlockingQueue (ArrayBlockingQueue) ===");
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2); // Bounded capacity of 2

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String order = "Order-" + i;
                    queue.put(order); // Blocks if queue is full
                    System.out.println("Produced: " + order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                Thread.sleep(200); // Simulate slower consumer
                for (int i = 1; i <= 3; i++) {
                    String order = queue.take(); // Blocks if queue is empty
                    System.out.println("Consumed: " + order);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println();
    }

    // 7 & 8. ConcurrentSkipListMap and ConcurrentSkipListSet
    private static void demoConcurrentSkipList() {
        System.out.println("=== 7 & 8. ConcurrentSkipListMap & ConcurrentSkipListSet ===");
        ConcurrentSkipListMap<Integer, String> leaderboard = new ConcurrentSkipListMap<>();
        leaderboard.put(300, "Alice");
        leaderboard.put(100, "Bob");
        leaderboard.put(200, "Charlie");

        System.out.println("Sorted Concurrent Map: " + leaderboard);
        System.out.println("First Entry: " + leaderboard.firstEntry());

        ConcurrentSkipListSet<String> sortedTags = new ConcurrentSkipListSet<>(Arrays.asList("java", "spring", "docker", "ai"));
        System.out.println("Sorted Concurrent Set: " + sortedTags);
        System.out.println();
    }

    // 10. Weakly Consistent Iterators
    private static void demoWeaklyConsistentIterator() {
        System.out.println("=== 10. Weakly Consistent Iterator ===");
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "One");
        map.put(2, "Two");

        Iterator<Integer> iterator = map.keySet().iterator();
        while (iterator.hasNext()) {
            Integer key = iterator.next();
            System.out.println("Reading key: " + key);
            if (key == 1) {
                map.put(3, "Three"); // Safe modification; no ConcurrentModificationException
            }
        }
        System.out.println("Final Map state: " + map);
    }
}
