# Java Collections Framework — Map Interface
**Package:** `corejava.collections.map`

---

## 1. Core Concepts
* **`Map<K, V>`:** Root interface (not part of `Collection`) storing unique keys mapped to values. Duplicate keys overwrite existing values; duplicate values are allowed.
* **HashMap Internal Working:**
    * Backed by `Node<K,V>[] table` (default capacity: `16`, load factor: `0.75`).
    * Index formula: `(n - 1) & hash(key)`.
    * **Collisions:** Stored as a singly linked list per bucket.
    * **Treeification (Java 8+):** Converts bucket list to a Red-Black Tree when bucket size >= 8 (`TREEIFY_THRESHOLD`) and array capacity >= 64 (`MIN_TREEIFY_CAPACITY`), improving worst-case lookup from O(n) to O(log n).
    * **Resizing:** Doubles capacity and rehashes when `size > capacity * 0.75`.

---

## 2. Quick Comparison Table

| Implementation | Ordering | Null Key / Values | Get / Put Time | Thread-Safe | Internal Structure |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`HashMap`** | Unordered | 1 `null` key / Multiple `null` | O(1) avg / O(log n) worst | No | Array + LinkedList / Red-Black Tree |
| **`LinkedHashMap`** | Insertion or Access order | 1 `null` key / Multiple `null` | O(1) avg / O(log n) worst | No | Hash table + Doubly-Linked List |
| **`TreeMap`** | Sorted (Natural / `Comparator`) | No `null` key / Multiple `null` | O(log n) | No | Red-Black Tree |
| **`Hashtable`** | Unordered | No `null` keys or values | O(1) avg / O(n) worst | Yes (Legacy) | Array + LinkedList |
| **`WeakHashMap`** | Unordered | 1 `null` key / Multiple `null` | O(1) avg | No | Hash table with `WeakReference` keys |
| **`IdentityHashMap`** | Unordered | 1 `null` key / Multiple `null` | O(1) avg | No | Linear-probing Object array (`==`) |
| **`EnumMap`** | Enum declaration order | No `null` key / Multiple `null` | O(1) | No | Compact flat array |

---

## 3. When to Use What (Application Scenarios)

* **`HashMap` -> General Lookup & In-Memory Indexing**
    * **Use when:** You need fast O(1) key-value lookups and iteration order does not matter.
    * **Real-world apps:** Storing user sessions by ID, counting word frequencies, or mapping product SKUs to prices.
* **`LinkedHashMap` -> Ordered Responses & LRU Caches**
    * **Use when:** You must preserve insertion order or track recent access order (`new LinkedHashMap<>(16, 0.75f, true)`).
    * **Real-world apps:** Building an in-memory LRU (Least Recently Used) cache, preserving JSON/API response field order, or maintaining browser/command history.
* **`TreeMap` (`SortedMap` / `NavigableMap`) -> Sorted Data & Range Queries**
    * **Use when:** Keys must stay continuously sorted or you need closest-match/range lookups (`subMap`, `floorKey`, `ceilingKey`, `higherEntry`).
    * **Real-world apps:** Leaderboards, financial order books, time-series event logs, or tax-bracket/tier-pricing calculators.
* **`EnumMap` -> Fixed State & Configuration Mapping**
    * **Use when:** All keys come from a single `enum` type (faster and much lower memory footprint than `HashMap`).
    * **Real-world apps:** Mapping order statuses (`PENDING`, `SHIPPED`, `DELIVERED`) to handlers, HTTP status codes to messages, or days of the week to schedules.
* **`WeakHashMap` -> Memory-Safe Metadata Caching**
    * **Use when:** Cached entries should be automatically garbage-collected once their keys are no longer referenced elsewhere in the application.
    * **Real-world apps:** Attaching temporary metadata or computed properties to UI components, classloaders, or heavy domain objects without causing memory leaks.
* **`IdentityHashMap` -> Object Graph & Reference Tracking**
    * **Use when:** Keys must be compared by memory reference (`k1 == k2`) rather than `.equals()`.
    * **Real-world apps:** Custom serialization/deep-cloning frameworks (detecting circular object references) or ORM entity persistence contexts.
* **`Hashtable` -> Legacy Code Only (Avoid in New Apps)**
    * **Use when:** Maintaining pre-Java 1.2 legacy codebases.
    * **Modern alternative:** Always use `ConcurrentHashMap` for thread-safe, high-concurrency applications.

---

## 4. Map Views & Essential Java 8+ Methods

### Map Views (Backed by the original Map)
* `keySet()` -> `Set<K>` of all keys.
* `values()` -> `Collection<V>` of all values.
* `entrySet()` -> `Set<Map.Entry<K, V>>` (fastest way to iterate over keys + values together).

### Essential Methods
```java
map.getOrDefault(key, defaultVal);          // Safe lookup without null checks
map.putIfAbsent(key, val);                  // Inserts only if key is missing/null
map.computeIfAbsent(key, k -> create(k));   // Lazy initialization (great for Map<K, List<V>>)
map.computeIfPresent(key, (k, v) -> v + 1); // Updates only if key exists
map.merge(key, 1, Integer::sum);            // Clean frequency/word counter
