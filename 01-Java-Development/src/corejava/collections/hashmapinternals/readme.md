# HashMap Internals & Mechanics

Package: `corejava.collections.hashmapinternals`

---

## 1. Internal Architecture & Mechanics

| Mechanism | Formula / Constant | How It Works |
| :--- | :--- | :--- |
| **Hashing Mechanism** | `(h = key.hashCode()) ^ (h >>> 16)` | Spreads high-order bits into low-order bits via XOR so upper bits still affect bucket selection when table capacity is small. |
| **Bucket Indexing** | `(n - 1) & hash` | Computes the array index using fast bitwise AND instead of modulo (`%`). Requires capacity `n` to always be a power of 2. |
| **Hash Collisions** | Different keys $\rightarrow$ same index | Happens when two distinct keys share the same `hashCode()` or resolve to the same lower bits of `(n - 1) & hash`. |
| **Collision Resolution** | Separate Chaining (`Node<K,V>`) | Stores colliding entries inside the same bucket as a singly linked list; `get()` checks `hash` first, then `equals()`. |
| **Load Factor** | `0.75f` (Default) | Space-time trade-off ratio (`threshold = capacity * loadFactor`). Default capacity `16` $\times$ `0.75f` = threshold of `12`. |
| **HashMap Resizing** | `newCap = oldCap << 1` | Doubles the internal `Node[]` array when `size > threshold`. Rehashes each node to either `oldIndex` or `oldIndex + oldCap` by testing `(e.hash & oldCap) == 0`. |
| **Tree Bins (Java 8+)** | `TREEIFY_THRESHOLD = 8`<br>`MIN_TREEIFY_CAPACITY = 64`<br>`UNTREEIFY_THRESHOLD = 6` | Converts a bucket's linked list into a **Red-Black Tree** (`TreeNode`) when a bin reaches 8 nodes (and table capacity $\ge 64$), improving worst-case lookup from $O(n)$ to $O(\log n)$. Converts back to a linked list if shrinking drops the bin to $\le 6$ nodes. |

---

## 2. When to Use What in Applications

| Application Scenario | Recommended Configuration / Choice | Reason |
| :--- | :--- | :--- |
| **General-purpose key-value lookups** | Default `new HashMap<>()` (`capacity = 16`, `loadFactor = 0.75f`) | Optimal balance between memory footprint and $O(1)$ average read/write latency. |
| **Loading a known number of items (e.g., batch DB results or config)** | Pre-size via `HashMap.newHashMap(expectedSize)` (Java 19+) or `new HashMap<>((int)(expectedSize / 0.75f) + 1)` | Prevents multiple expensive $O(n)$ array copies and rehash pauses during bulk insertion. |
| **Ultra-low-latency read paths (e.g., in-memory routing tables)** | Lower load factor (e.g., `new HashMap<>(cap, 0.50f)`) | Resizes earlier to keep bucket chains short and minimize pointer chasing. |
| **Memory-tight environments with infrequent lookups** | Higher load factor (e.g., `new HashMap<>(cap, 0.85f)`) | Reduces wasted empty bucket slots in the backing `Node[]` array. |
| **Keys with potentially poor or adversarial hash distribution** | Ensure keys implement `Comparable<K>` (e.g., `String`, `Integer`, `Long`) | Enables `TreeNode` Red-Black Trees to use `compareTo()` as a fast tie-breaker when hashes collide. |
| **Multi-threaded concurrent reads and writes** | Use `ConcurrentHashMap` instead of `HashMap` | Unsynchronized `HashMap` resizing under concurrent writes can corrupt internal node pointers or lose updates. |
