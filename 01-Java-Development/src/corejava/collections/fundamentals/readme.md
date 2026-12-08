# Java Collections Framework Fundamentals
**Package:** `corejava.collections.fundamentals`

## 1. Why Collections Framework & Problems with Arrays
* **Problems with Arrays:**
    * **Fixed size:** Cannot grow or shrink dynamically at runtime.
    * **Homogeneous only:** Stores only one data type (unless using `Object[]`, losing type safety).
    * **No built-in algorithms:** Requires manual coding for sorting, searching, or inserting/deleting in the middle.
* **Why Collections:** Provides dynamic resizing, ready-to-use data structures, and built-in algorithms (`sort`, `search`, `shuffle`).

## 2. What is the Collections Framework & Architecture
* **Definition:** A unified architecture in `java.util` for representing and manipulating groups of objects as a single unit.
* **3 Core Pillars:**
    1. **Interfaces:** Abstract data types (`List`, `Set`, `Queue`, `Map`).
    2. **Implementations:** Concrete classes (`ArrayList`, `HashSet`, `LinkedList`, `HashMap`).
    3. **Algorithms:** Polymorphic utility methods (`Collections.sort()`, `Collections.binarySearch()`).

## 3. `Iterable` & `Collection` Interfaces
* **`Iterable<T>` (`java.lang`):** Root interface enabling the enhanced `for-each` loop via `iterator()`.
* **`Collection<E>` (`java.util`):** Extends `Iterable`. Root interface for `List`, `Set`, and `Queue`, providing `add()`, `remove()`, `size()`, `clear()`, and `contains()`.
* *Note:* `Map` is part of the framework but does **not** extend `Collection`.

## 4. `Collection` vs `Collections`

| Feature | `Collection` | `Collections` |
| :--- | :--- | :--- |
| **Type** | **Interface** (`java.util.Collection`) | **Utility Class** (`java.util.Collections`) |
| **Purpose** | Represents a group of objects as a single unit. | Provides `static` helper methods to manipulate collections. |
| **Examples** | `add()`, `remove()`, `size()`, `iterator()` | `sort()`, `reverse()`, `max()`, `min()`, `unmodifiableList()` |

## 5. `Iterator` vs `ListIterator`
* **`Iterator`:** Works on all collections (`List`, `Set`, `Queue`). **Forward-only** (`hasNext()`, `next()`) and allows safe deletion (`remove()`).
* **`ListIterator`:** Works **only on `List`**. **Bi-directional** (`hasPrevious()`, `previous()`), tracks indices (`nextIndex()`), and supports `add()` and `set()`.

## 6. Fail-Fast vs Fail-Safe Iteration
* **Fail-Fast:** Iterates directly over the original collection using an internal `modCount`. Throws `ConcurrentModificationException` if modified structurally outside the iterator *(e.g., `ArrayList`, `HashMap`, `HashSet`)*.
* **Fail-Safe (Weakly Consistent):** Iterates over a snapshot/clone or concurrent structure. Does **not** throw exceptions if modified mid-iteration *(e.g., `CopyOnWriteArrayList`, `ConcurrentHashMap`)*.

## 7. `Comparable` Terminology & Hierarchy
* **`Comparable<T>` (`java.lang`):** Defines the **natural ordering** of a class by overriding `compareTo(T o)`.
* **Hierarchy Role:** Sorted collections like `TreeSet` (`NavigableSet`/`SortedSet`) and `TreeMap` (`NavigableMap`/`SortedMap`) rely on `Comparable` (or a `Comparator`) to automatically maintain sorted order.
