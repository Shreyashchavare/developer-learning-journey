# Advanced Collections (`corejava.collections.advanced`)

## 1. Core Concepts Summary

* **`Collections` Utility Class:** Provides static helper methods for sorting (`sort`), binary searching (`binarySearch`), reversing (`reverse`), shuffling (`shuffle`), frequency checks (`frequency`), and wrapping collections.
* **Synchronized Collections:** Created via `Collections.synchronizedList/Set/Map()`. Wraps a standard collection with a single object-level lock (`mutex`).
    * *Caveat:* High lock contention; requires manual `synchronized` blocks during iteration and compound operations to avoid `ConcurrentModificationException`.
* **`ConcurrentHashMap`:** High-concurrency thread-safe `Map` using **bucket-level locking** (CAS + `synchronized` on bucket heads).
    * *Rules:* Disallows `null` keys and values; provides atomic operations (`putIfAbsent`, `computeIfAbsent`, `merge`).
* **`CopyOnWriteArrayList` & `CopyOnWriteArraySet`:** Thread-safe collections that clone the underlying array on every write (`add`, `set`, `remove`). Reads are completely lock-free.
* **`BlockingQueue` Implementations:** Thread-safe queues for **Producer-Consumer** workflows that block on `put()` when full and `take()` when empty.
    * `ArrayBlockingQueue`: Fixed-capacity, array-backed (FIFO).
    * `LinkedBlockingQueue`: Optionally bounded, node-backed, separate head/tail locks for higher throughput.
    * `PriorityBlockingQueue`: Unbounded, orders items by natural ordering or `Comparator`.
* **`ConcurrentSkipListMap` & `ConcurrentSkipListSet`:** Thread-safe, sorted equivalents of `TreeMap` and `TreeSet` backed by a lock-free **Skip List** ($O(\log n)$ operations). Disallows `null`.
* **Weakly Consistent Iterators:** Used by `java.util.concurrent` collections. Never throw `ConcurrentModificationException`, guarantee visiting elements at most once, and may or may not reflect concurrent updates made after iterator creation.

---

## 2. Synchronized vs. Concurrent Collections

| Feature | Synchronized Collections | Concurrent Collections (`java.util.concurrent`) |
| :--- | :--- | :--- |
| **Locking Strategy** | Coarse-grained (locks entire object) | Fine-grained (bucket-level, CAS, or copy-on-write) |
| **Read Throughput** | Low under contention (readers block) | Very high (mostly lock-free reads) |
| **Iterator Behavior** | **Fail-fast** (throws CME) | **Weakly consistent** (never throws CME) |
| **Manual Sync Needed?** | Yes, for iteration & compound actions | No, atomic & thread-safe out of the box |
| **Null Elements/Keys** | Allowed (if wrapped collection allows) | Disallowed in `ConcurrentHashMap`, SkipList, Queues |

---

## 3. When to Use What in Applications

* **High-traffic in-memory cache / session store:** Use **`ConcurrentHashMap`** for fast lock-free reads and atomic updates (`computeIfAbsent`, `merge`).
* **Real-time leaderboards / time-series event logs:** Use **`ConcurrentSkipListMap`** or **`ConcurrentSkipListSet`** when you need both thread safety and sorted order.
* **Event listeners / feature flags / configuration lists:** Use **`CopyOnWriteArrayList`** or **`CopyOnWriteArraySet`** when reads vastly outnumber rare writes.
* **Background worker pools / task pipelines:**
    * Use **`ArrayBlockingQueue`** when you need strict memory bounds (backpressure) with a fixed queue size.
    * Use **`LinkedBlockingQueue`** for higher producer-consumer throughput with decoupled head/tail locks.
    * Use **`PriorityBlockingQueue`** for task schedulers where urgent tasks must execute first.
* **Single-threaded list manipulations:** Use **`Collections`** utility methods (`sort`, `binarySearch`, `unmodifiableList`).
* **Legacy API compatibility only:** Use **`Collections.synchronized*`** wrappers (avoid in new concurrent designs).
