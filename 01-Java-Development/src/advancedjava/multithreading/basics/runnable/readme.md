# `Runnable` Interface — Revision & Decision Guide

**Package:** `advancedjava.multithreading.basics.runnable`

---

## 1. Quick Concept Summary

* **`Runnable` Interface:** A `@FunctionalInterface` in `java.lang` with a single abstract method `void run()`. It represents the **job/task** to execute, separating *what* runs from *who* runs it (`Thread`).
* **Implementing `Runnable`:** Define a reusable task class using `class Task implements Runnable` and override `run()`.
* **Passing to `Thread`:** `Runnable` has no `start()` method. Pass it into `new Thread(task)` and call `.start()` to create a new call stack.
* **Lambda Implementation:** Since `Runnable` has only one abstract method, write inline tasks concisely with `() -> { ... }`.
* **Shared Task Execution:** Passing the **same `Runnable` instance** to multiple `Thread` objects allows them to execute the same code and share its instance variables (must use `synchronized` when modifying shared state).

---

## 2. `Runnable` vs. `Thread`

| Feature | `Runnable` Interface | `Thread` Class |
| :--- | :--- | :--- |
| **Role** | Defines the **task** (job) | Defines the **worker** (execution) |
| **Inheritance** | Leaves `extends` free for another class | Uses up Java's single `extends` slot |
| **Object Sharing** | One task instance shared across many threads | Each thread is a separate object |
| **Thread Pools** | Works directly with `ExecutorService` | Not designed for task-submission APIs |

---

## 3. When to Use What & Why

### A. `implements Runnable` (Separate Class)
* **When to use:** When the task is complex, reusable across multiple places, needs constructor parameters, or holds shared state across threads.
* **Why:** Keeps business logic modular, testable, and decoupled from thread lifecycle management.

### B. Lambda `() -> { ... }` (Inline `Runnable`)
* **When to use:** For short, one-off background tasks (e.g., logging, cleanup, simple async notifications) that are not reused elsewhere.
* **Why:** Eliminates boilerplate class definitions and keeps code clean and readable.

### C. Shared `Runnable` Instance Across Multiple `Thread`s
* **When to use:** When multiple worker threads must operate on the exact same dataset or counter (e.g., ticket booking, queue consumers).
* **Why:** All threads reference the same heap object, making state sharing direct—though it requires `synchronized` or atomic variables to prevent race conditions.

### D. `extends Thread` (Rarely Used)
* **When to use:** Almost never—only when you specifically need to override or customize core `Thread` class behaviors itself.
* **Why:** Extending `Thread` tightly couples your task to the execution mechanism, wastes your single inheritance slot, and prevents reuse in `ExecutorService` thread pools.
