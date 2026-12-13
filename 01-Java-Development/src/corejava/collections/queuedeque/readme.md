# Queue and Deque – Quick Notes
**Package:** `corejava.collections.queue`

---

## 1. Core Concepts
* **Queue (`java.util.Queue`):** Holds elements prior to processing.
    * **Exception-throwing methods:** `add(e)`, `remove()`, `element()`
    * **Special-value methods (preferred):** `offer(e)`, `poll()`, `peek()` (returns `false` or `null` instead of crashing)
* **FIFO vs. LIFO:**
    * **FIFO (First-In, First-Out):** Oldest element is processed first (standard Queue).
    * **LIFO (Last-In, First-Out):** Newest element is processed first (Stack behavior).
* **Deque (`java.util.Deque`):** Double-Ended Queue; supports insertion, removal, and inspection at both ends (`First` and `Last`). Replaces legacy `java.util.Stack`.
* **ArrayDeque:** Resizable circular-array implementation of `Deque`. Faster than `LinkedList` (better CPU cache locality) and `Stack` (unsynchronized). Prohibits `null`.
* **LinkedList as Queue:** Implements both `List` and `Deque`. Allows `null` elements, but has higher memory overhead per element due to node pointers.
* **PriorityQueue:** Backed by a **binary min-heap**. Processes elements by natural order (`Comparable`) or custom `Comparator` rather than FIFO. `poll()` takes $O(\log n)$. Prohibits `null`.
* **BlockingQueue (`java.util.concurrent`):** Thread-safe queue for Producer-Consumer patterns. `put()` blocks when full; `take()` blocks when empty.

---

## 2. Implementation Comparison

| Implementation | Ordering | Data Structure | `null` Allowed? | Thread-Safe? | Insert / Remove / Peek |
| :--- | :--- | :--- | :---: | :---: | :--- |
| **`ArrayDeque`** | FIFO / LIFO | Circular Array | No | No | $O(1)^*$ / $O(1)$ / $O(1)$ |
| **`LinkedList`** | FIFO / LIFO | Doubly-Linked List | Yes | No | $O(1)$ / $O(1)$ / $O(1)$ |
| **`PriorityQueue`** | Priority (Heap) | Binary Min-Heap | No | No | $O(\log n)$ / $O(\log n)$ / $O(1)$ |
| **`ArrayBlockingQueue`** | FIFO | Bounded Array + Locks | No | Yes | $O(1)$ / $O(1)$ / $O(1)$ |

*\*Amortized $O(1)$ due to occasional array resizing.*

---

## 3. When to Use What in Applications

* **Use `ArrayDeque` (as Queue)** $\rightarrow$ Default choice for standard **FIFO** tasks (e.g., BFS traversal, request buffering, print spoolers) when thread safety is not needed.
* **Use `ArrayDeque` (as Stack)** $\rightarrow$ Default choice for **LIFO** operations (e.g., undo/redo history, browser navigation, expression parsing) instead of `java.util.Stack`.
* **Use `PriorityQueue`** $\rightarrow$ When items must be processed by **urgency, weight, or rank** rather than arrival order (e.g., job schedulers, Dijkstra's algorithm, Top-K problems).
* **Use `LinkedList`** $\rightarrow$ Only when you explicitly need `null` elements in a queue or frequent $O(1)$ removals during iteration via `Iterator`.
* **Use `ArrayBlockingQueue` / `LinkedBlockingQueue`** $\rightarrow$ In **multi-threaded Producer-Consumer** architectures (e.g., thread pools, background worker queues, async logging pipelines).
