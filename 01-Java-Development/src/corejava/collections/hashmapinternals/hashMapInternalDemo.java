package corejava.collections.hashmapinternals;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

// Key with a forced constant hashCode to trigger hash collisions and treeification
class CollidingKey {
    private final  int id;
    public CollidingKey(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return 42; // Deliberate collision for every instance
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof CollidingKey)) return false;
        return this.id == ((CollidingKey)obj).id;
    }

    @Override
    public String toString() {
        return "Key - " +  this.id;
    }
}

public class hashMapInternalDemo {
    // Mirrors java.util.HashMap.hash(Object Key)
    static int spreadHash(Object key) {
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    //Mirrors bucket index calculation: (n - 1) & Hash
    static int bucketIndex(int spreadHash, int capacity){
        return (capacity - 1) & spreadHash;
    }
    public static void main(String[] args) {
        // --- 1. Hashing & Bucket Indexing Demo ---
        String sampleKey = "JavaCollections";
        int rawHash = sampleKey.hashCode();
        int finalHash = spreadHash(sampleKey);
        int defaultCapacity = 16;

        System.out.println("Raw hashCode: " + rawHash);
        System.out.println("Spread hashCode: " + finalHash);
        System.out.println("Bucket index (cap = 16): " + bucketIndex(rawHash, defaultCapacity));


        // --- 2. Load Factor & Resizing Demo ---
        // Initial capacity = 4, load factor = 0.75 -> threshold = 3
        Map<String, Integer> resizeMap = new HashMap<>(4, 0.75f);
        resizeMap.put("A", 1);
        resizeMap.put("B", 2);
        resizeMap.put("C", 3); // Reaches threshold (3)
        resizeMap.put("D", 4); // Exceeds threshold -> triggers resize from 4 to 8
        System.out.println("\nResized map size: " + resizeMap.size());

        // --- 3. Collision Resolution & Tree Bin Conversion Demo ---
        // Start with capacity 64 (MIN_TREEIFY_CAPACITY) so treeification triggers at 8 collisions
        HashMap<CollidingKey, String> treeBinMap = new HashMap<>(64);

        for (int i = 1; i <= 10; i++) {
            treeBinMap.put(new CollidingKey(i), "Value-" + i);
            if (i == 7 || i == 8 || i == 9) {
                inspectBucketNodeType(treeBinMap, 42, i);
            }
        }
    }

    // Uses reflection (run with --add-opens java.base/java.util=ALL-UNNAMED if on Java 16+)
    private static void inspectBucketNodeType(HashMap<?, ?> map, int rawHash, int count) {
        try {
            Field tableField = HashMap.class.getDeclaredField("table");
            tableField.setAccessible(true);
            Object[] table = (Object[]) tableField.get(map);
            int idx = bucketIndex(rawHash ^ (rawHash >>> 16), table.length);
            Object bucketHead = table[idx];
            System.out.println("After " + count + " collisions at bucket[" + idx + "] -> Head class: "
                    + bucketHead.getClass().getSimpleName());
        } catch (Exception e) {
            System.out.println("After " + count + " collisions -> (Pass --add-opens java.base/java.util=ALL-UNNAMED to inspect internal Node/TreeNode class)");
        }
    }
}
