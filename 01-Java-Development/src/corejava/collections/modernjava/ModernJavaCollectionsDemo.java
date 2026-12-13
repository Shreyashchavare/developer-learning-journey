package corejava.collections.modernjava;

import java.util.*;

public class ModernJavaCollectionsDemo {
    public static void main(String[] args) {
        demonstrateVar();
        demonstrateFactoryMethods();
        demonstrateCopyOfVsUnmodifiableView();
        demonstrateSequencedCollection();
        demonstrateSequencedSetAndMap();
    }

    // var Java 10
    private static void demonstrateVar() {
        System.out.println("=== 1. Var (Local Variable Type Inference ===");

        // Compiler infers ArrayList<String>
        var languages = new ArrayList<String>();
        languages.add("Java 21");
        languages.add("Python ");

        // Compiler infers Map<String, List<Integer>>
        var scoresByUser = new HashMap<String, List<Integer>>();
        scoresByUser.put("Alice", List.of(1, 2, 3));

        //work cleanly in enhanced for loops
        for (var entry : scoresByUser.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();

    }

    //List.of(), Set.of(), Map.of(), Map.ofEntries() (Java 9)
    private static void demonstrateFactoryMethods() {
        System.out.println("=== 2. Immutable Factory Methods ===");
        List<String> immutableList = List.of("Spring", "Hibernate", "Kafka");
        Set<Integer> immutableSet = Set.of(10, 20, 30);

        // Map.of() supports up to 10 key-value pairs
        Map<String, Integer> httpStatus = Map.of(
                "OK", 200,
                "NOT FOUND", 404,
                 "SERVER_ERROR", 500
        );

        // Map.ofEntries() supports any number of entries
        Map<String, String> countryCodes = Map.ofEntries(
                Map.entry("IN", "India"),
                Map.entry("US", "United States"),
                Map.entry("JP", "Japan"),
                Map.entry("DE", "Germany")
        );

        System.out.println("List.of: " + immutableList);
        System.out.println("Set.of: " + immutableSet);
        System.out.println("Map.of: " + httpStatus);
        System.out.println("Map.ofEntries: " + countryCodes);

        // Proof of immutability
        try {
            immutableList.add("Docker");
        } catch (UnsupportedOperationException e) {
            System.out.println("Caught expected exception on List.of().add(): " + e);
        }

        // Proof of duplicate rejection in Set.of()
        try {
            Set.of("A", "A");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception on duplicate Set.of(): " + e.getMessage());
        }
        System.out.println();
    }

//    copyOf() vs Collections.unmodifiableXxx()
    private static void demonstrateCopyOfVsUnmodifiableView() {
        System.out.println("=== 3. copyof() vs Unmodifiable View ===");

        List<String> mutableSource = new ArrayList<>();
        mutableSource.add("Read");
        mutableSource.add("Write");

        // Unmodifiable VIEW (still backed by mutableSource)
        List<String> unmodifiableView = Collections.unmodifiableList(mutableSource);

        // Defensive Immutable COPY (completely detached snapshot)
        List<String> immutableCopy = List.copyOf(mutableSource);

        // Mutate the original list
        mutableSource.add("Execute");

        System.out.println("Original after mutation : " + mutableSource);
        System.out.println("Unmodifiable View       : " + unmodifiableView + " (Reflects source change!)");
        System.out.println("List.copyOf() Snapshot  : " + immutableCopy + " (Unaffected!)");

        // Set.copyOf() and Map.copyOf()
        Set<String> setCopy = Set.copyOf(mutableSource);
        Map<String, Integer> mutableMap = new HashMap<>(Map.of("A", 1, "B", 2));
        Map<String, Integer> mapCopy = Map.copyOf(mutableMap);

        // Optimization: copyOf() on an already-immutable collection returns the same instance
        List<String> secondCopy = List.copyOf(immutableCopy);
        System.out.println("Same reference when already immutable? " + (immutableCopy == secondCopy));
        System.out.println("Set.copyOf: " + setCopy + " | Map.copyOf: " + mapCopy);
        System.out.println();
    }

//    SequencedCollection & first/last/reversed operations (Java 21)
    private static void demonstrateSequencedCollection() {
        System.out.println("=== 4. Sequenced Collection (Java 21)===");

        SequencedCollection<String> tasks = new ArrayList<>(List.of("Design", "Code", "Test"));

        tasks.addFirst("Requirement Analysis");
        tasks.addLast("Deploy");

        System.out.println("Tasks: " + tasks);
        System.out.println("First: " + tasks.getFirst() + " | Last: " + tasks.getLast());

        // reversed() returns a live reverse-ordered view
        SequencedCollection<String> reversedTasks = tasks.reversed();
        System.out.println("Reversed view: " + reversedTasks);

        // Removing from reversed view modifies the underlying collection
        String removed = reversedTasks.removeFirst(); // Removes "Deploy"
        System.out.println("Removed via reversed().removeFirst(): " + removed);
        System.out.println("Original after reverse modification: " + tasks);
        System.out.println();
    }

//    SequencedSet and SequencedMap (Java 21)
    private static void demonstrateSequencedSetAndMap() {
        System.out.println("=== 5. Sequenced Set & SequencedMap (Java 21)===");

        // LinkedHashSet implements SequencedSet
        SequencedSet<String> recentPages = new LinkedHashSet<>();
        recentPages.add("Home");
        recentPages.add("Profile");
        recentPages.add("Settings");

        // Moving an existing element to the front in LinkedHashSet
        recentPages.addFirst("Settings");
        System.out.println("SequencedSet after addFirst(\"Settings\"): " + recentPages);
        System.out.println("Reversed SequencedSet: " + recentPages.reversed());

        // TreeSet also implements SequencedSet (sorted order)
        SequencedSet<Integer> sortedNumbers = new TreeSet<>(Set.of(40, 10, 30, 20));
        System.out.println("TreeSet getFirst(): " + sortedNumbers.getFirst() + ", getLast(): " + sortedNumbers.getLast());

        // LinkedHashMap implements SequencedMap
        SequencedMap<Integer, String> lruCache = new LinkedHashMap<>();
        lruCache.put(1, "One");
        lruCache.put(2, "Two");
        lruCache.put(3, "Three");

        lruCache.putFirst(0, "Zero");
        lruCache.putLast(4, "Four");

        System.out.println("SequencedMap: " + lruCache);
        System.out.println("First Entry : " + lruCache.firstEntry());
        System.out.println("Last Entry  : " + lruCache.lastEntry());
        System.out.println("Reversed Map: " + lruCache.reversed());

        // Poll (retrieve and remove) first/last entries
        System.out.println("Polled First: " + lruCache.pollFirstEntry());
        System.out.println("Polled Last : " + lruCache.pollLastEntry());
        System.out.println("Remaining Map: " + lruCache);
    }
}
