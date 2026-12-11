# Java Collections Framework – `Set` Interface Notes
**Package:** `corejava.collections.set`

---

## 1. Core Concepts & Implementations

* **`Set` Interface (`java.util.Set`):** Extends `Collection`. Models a mathematical set—**no duplicate elements** allowed and **no index-based access** (no `get(index)`).
* **`HashSet`:**
    * Backed by a `HashMap`.
    * **Unordered** (hash-based), **O(1)** average time for `add`, `remove`, and `contains`.
    * Allows **at most one `null`** element.
* **Internal Working of `HashSet`:**
    * Creating `new HashSet<>()` initializes an internal `HashMap<E, Object>`.
    * Calling `set.add(e)` executes `map.put(e, PRESENT)`, where `PRESENT` is a static dummy `new Object()`.
    * Relies on `hashCode()` (to locate the bucket) and `equals()` (to check uniqueness inside the bucket).
* **`LinkedHashSet`:**
    * Extends `HashSet` and is backed by a `LinkedHashMap`.
    * Maintains a doubly-linked list across entries to preserve **insertion order**.
    * **O(1)** average performance with slightly higher memory overhead; allows **one `null`**.
* **`SortedSet` Interface:** Extends `Set`. Maintains elements in ascending order (`Comparable` or `Comparator`). Provides range views: `first()`, `last()`, `headSet()`, `tailSet()`, and `subSet()`.
* **`NavigableSet` Interface:** Extends `SortedSet`. Adds closest-match lookups (`lower()`, `floor()`, `ceiling()`, `higher()`) and polling/reverse views (`pollFirst()`, `pollLast()`, `descendingSet()`).
* **`TreeSet`:**
    * Implements `NavigableSet` (and `SortedSet`); backed by a `TreeMap` (**Red-Black Tree**).
    * **O(log n)** time complexity for basic operations.
    * **Does not allow `null`** (throws `NullPointerException` when comparing elements).

---

## 2. `HashSet` vs `LinkedHashSet` vs `TreeSet`

| Feature | `HashSet` | `LinkedHashSet` | `TreeSet` |
| :--- | :--- | :--- | :--- |
| **Internal Data Structure** | `HashMap` (Hash Table) | `LinkedHashMap` (Hash Table + Doubly Linked List) | `TreeMap` (Red-Black Tree) |
| **Iteration Order** | Unordered | Insertion order | Sorted (Natural or `Comparator`) |
| **Time Complexity** | O(1) avg | O(1) avg | O(log n) |
| **`null` Allowed?** | Yes (max 1) | Yes (max 1) | **No** (`NullPointerException`) |
| **Duplicate Check** | `hashCode()` & `equals()` | `hashCode()` & `equals()` | `compareTo()` / `compare()` (`== 0`) |

---

## 3. Duplicate Handling & Custom Objects

* **Duplicate Behavior:** Calling `set.add(duplicate)` **does not overwrite** the existing element; it keeps the original element and returns `false`.
* **Custom Objects in `HashSet` / `LinkedHashSet`:**
    * You **must override both `equals()` and `hashCode()`** using the same fields.
    * **Trap:** Never mutate fields used in `hashCode()` after adding an object to a `HashSet`, or `contains()`/`remove()` will fail to find it.
* **Custom Objects in `TreeSet`:**
    * Class must implement `Comparable<T>` or pass a `Comparator<T>` to `new TreeSet<>(comparator)`.
    * **Trap:** `TreeSet` ignores `equals()`. If a `Comparator` returns `0` (e.g., two employees with the same salary), the second object is treated as a duplicate and dropped. Always include a unique tie-breaker (e.g., `.thenComparingInt(Employee::getId)`).

---

## 4. Where to Use What?

* **Use `HashSet` when:**
    * You need the **fastest possible lookup and deduplication** (`O(1)`).
    * Element order does not matter (e.g., checking unique user IDs, filtering duplicate tags, membership checks).
* **Use `LinkedHashSet` when:**
    * You need to **remove duplicates while preserving the exact order** items arrived (e.g., deduplicating a `List` without scrambling its sequence, maintaining a unique recent-history queue).
* **Use `TreeSet` when:**
    * You need elements **continuously sorted** at all times without manually calling `Collections.sort()`.
    * You need **range queries or closest-match navigation** (`subSet()`, `floor()`, `ceiling()`, `first()`, `last()`) (e.g., leaderboards, scheduled timestamps, price brackets).
