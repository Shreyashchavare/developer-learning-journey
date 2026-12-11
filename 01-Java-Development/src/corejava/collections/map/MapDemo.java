package corejava.collections.map;

import java.util.*;

public class MapDemo {
    // enum
    enum Priority{
        LOW,MEDIUM,HIGH, CRITICAL
    }

    public static void main(String[] args) throws InterruptedException{
        demonstrateCoreMaps();
        demonstrateSortedAndNavigableMap();
        demonstrateSpecializedMaps();
        demonstrateViewsAndModernMethods();
    }

    //Map, HashMap, LinkedHashMap, HashTable
    private static void demonstrateCoreMaps(){
        System.out.println("=== 1. Core Maps (HashMap, LinkedHashMap, TreeMap) ===");

        Map<String, Integer> hashMap = new HashMap<String, Integer>();
        hashMap.put("Java", 21);
        hashMap.put("Python", 3);
        hashMap.put(null, 0);
        hashMap.put("Go", null);

        System.out.println("HashMap(unordered): " + hashMap);


        //Access - order LinkedHashMap
        Map<String, String> lruCache = new LinkedHashMap<>(4, 0.75f, true);
        lruCache.put("page1", "Home");
        lruCache.put("Page2", "Profile");
        lruCache.put("page3", "Settings");
        lruCache.get("page1");// Move page 1 to the end recently accessed
        System.out.println("LinkedHashMap (access-order): " + lruCache);

        Hashtable<Integer, String>  hashTable = new Hashtable<>();
        hashTable.put(101, "Server-A");
        hashTable.put(102, "Server-B");
        //hasTable.put(null, Test); // Throws NullPointerException
        System.out.println("Hashtable(Synchronised Legacy): " + hashTable + "\n");

    }

    // Tree, SortedMap, NavigableMap
    private static void demonstrateSortedAndNavigableMap(){
        System.out.println("=== 2. TreeMap, SortedMap & NavigableMap ===");

        NavigableMap<Integer, String> rankMap = new TreeMap<>();
        rankMap.put(100, "Bronze");
        rankMap.put(500, "Silver");
        rankMap.put(1000, "Gold");
        rankMap.put(2500, "Platinum");

        System.out.println("Sorted entries: " + rankMap);
        //SortedMap range view
        System.out.println("headMap(1000): " + rankMap.headMap(1000));
        //Navigable Lookup
        System.out.println("floorKey(750) [<= 750] :" +  rankMap.floorKey(750));
        System.out.println("ceilingKey(750) [>= 750] : " +  rankMap.ceilingKey(750));
        System.out.println("higherEntry(1000) [> 1000] : " +  rankMap.higherEntry(1000));
        System.out.println("descendingMap() : " + rankMap.descendingMap() + "\n");
    }

    // WeakHashMap, IdentityHashMap,EnumMap
    private static void demonstrateSpecializedMaps() throws InterruptedException {
        System.out.println("=== 3. Specialized Maps (Weak, Identity, Enum) ===");

        //WeakHashMap: Entry is eligible for GC when key has no strong reference
        Map<Object, String> weakMap = new WeakHashMap<>();
        Object tempKey = new Object();
        weakMap.put(tempKey, "Temporary Metadata");
        System.out.println("WeakHashMap before GC: " + weakMap);
        tempKey = null;
        System.gc();
        Thread.sleep(100);
        System.out.println("WeakHashMap after GC: " + weakMap);

        // IdentityHashMap: Uses == instead of equals()
        Map<String, String> identityMap = new IdentityHashMap<>();
        String k1 = new String("Token");
        String k2 = new String("Token");
        identityMap.put(k1, "Session-1");
        identityMap.put(k2, "Session-2"); // Treated as distinct key because k1 != k2
        System.out.println("IdentityHashMap size (expected 2): " + identityMap.size());


        // EnumMap: Fast array-backed map for enums
        EnumMap<Priority, String> slaMap = new EnumMap<>(Priority.class);
        slaMap.put(Priority.CRITICAL, "15 mins");
        slaMap.put(Priority.HIGH, "1 hour");
        slaMap.put(Priority.LOW, "24 hours");
        System.out.println("EnumMap (enum order): " + slaMap + "\n");
    }

    // Map Views & Important Java 8+ Methods
    private static void demonstrateViewsAndModernMethods() {
        System.out.println("=== 4. Map Views & Java 8+ Methods ===");

        Map<String, Integer> wordCounts = new HashMap<>();
        List<String> words = List.of("java", "map", "java", "set", "map", "java");

        // merge() for clean frequency counting
        for (String w : words) {
            wordCounts.merge(w, 1, Integer::sum);
        }

        // computeIfAbsent() & getOrDefault()
        wordCounts.computeIfAbsent("list", k -> k.length());
        int streamCount = wordCounts.getOrDefault("stream", 0);
        System.out.println("Stream count (default): " + streamCount);

        // Map Views: keySet(), values(), entrySet()
        System.out.println("Keys: " + wordCounts.keySet());
        System.out.println("Values: " + wordCounts.values());

        System.out.println("Iterating entrySet():");
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
