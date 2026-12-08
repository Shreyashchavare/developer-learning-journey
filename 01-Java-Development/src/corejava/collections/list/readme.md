# `List` Interface & Implementations
**Package:** `corejava.collections.list`

## 1. `List` Interface
* Extends `Collection` (`java.util.List`).
* Represents an **ordered sequence**: maintains **insertion order**, allows **duplicates**, permits multiple `null` values, and supports **index-based** access (`get`, `set`).

## 2. `ArrayList` & Internal Working
* **Backing Structure:** Dynamic `Object[]` array (`elementData`).
* **Capacity & Growth:** Default initial capacity is **10** (allocated on first `add()`). Grows by **1.5x** (`oldCapacity + (oldCapacity >> 1)`) via `Arrays.copyOf()`.
* **Performance:** Contiguous memory makes random access (`get(i)`) $O(1)$, while middle insertions/deletions are $O(n)$ due to element shifting.

## 3. `LinkedList` & Internal Working
* **Backing Structure:** **Doubly Linked List** (`Node<E>` containing `prev`, `item`, and `next` pointers). Implements both `List` and `Deque`.
* **Traversal:** `get(index)` checks if the index is in the first or second half and traverses from `first` or `last` accordingly ($O(n)$).
* **Performance:** Fast head/tail insertions and deletions ($O(1)$ pointer updates), but higher memory overhead per element.

## 4. `ArrayList` vs `LinkedList`

| Feature | `ArrayList` | `LinkedList` |
| :--- | :--- | :--- |
| **Data Structure** | Dynamic Array (`Object[]`) | Doubly Linked List (`Node` objects) |
| **Interfaces** | `List`, `RandomAccess` | `List`, `Deque`, `Queue` |
| **Random Access (`get`)** | **Fast** — $O(1)$ | **Slow** — $O(n)$ |
| **Insert / Delete (Ends)** | $O(1)$ amortized (tail) / $O(n)$ (head) | **Fast** — $O(1)$ (head & tail) |
| **Memory Overhead** | Low | High (stores `prev` & `next` pointers) |
| **Best Use Case** | Frequent reads & iteration | Frequent additions/removals at ends |

## 5. Legacy Classes: `Vector` & `Stack`
* **`Vector`:** Thread-safe (`synchronized`) dynamic array from Java 1.0. Doubles capacity (**2x**) when full. Slower in single-threaded apps due to lock overhead. *(Modern alternative: `Collections.synchronizedList()` or `CopyOnWriteArrayList`)*.
* **`Stack`:** Extends `Vector`; follows **LIFO** (`push()`, `pop()`, `peek()`). Breaks strict stack encapsulation because it inherits index methods from `Vector`. *(Modern alternative: `ArrayDeque`)*.

## 6. `ListIterator` in `List` Context
* Maintains a cursor positioned **between** elements, preventing skipped items during mid-loop edits.
* Can initialize at a specific index via `list.listIterator(int index)` and supports forward/backward traversal alongside `add()`, `set()`, and `remove()`.

## 7. Sorting & Searching Lists
* **Sorting:** `Collections.sort(list)` or `list.sort(Comparator)` uses TimSort ($O(n \log n)$).
* **Searching:** `Collections.binarySearch(list, key)` runs in $O(\log n)$. **The list must be sorted first**, or the result is undefined. Returns `(-(insertionPoint) - 1)` if not found.

## 8. Time Complexity Comparisons

| Operation | `ArrayList` | `LinkedList` | `Vector` | `Stack` |
| :--- | :---: | :---: | :---: | :---: |
| **`get(int index)`** | $O(1)$ | $O(n)$ | $O(1)$ | $O(1)$ |
| **`add(E e)` (at end)** | $O(1)$* | $O(1)$ | $O(1)$* | $O(1)$* |
| **`add(0, E e)` (at head)** | $O(n)$ | $O(1)$ | $O(n)$ | $O(n)$ |
| **`add/remove` (middle)** | $O(n)$ | $O(n)$** | $O(n)$ | $O(n)$ |
| **`contains(Object o)`** | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |

*\*Amortized $O(1)$ (occasional resize takes $O(n)$).*  
*\*\*Locating the middle node takes $O(n)$; rewiring the pointers takes $O(1)$.*
