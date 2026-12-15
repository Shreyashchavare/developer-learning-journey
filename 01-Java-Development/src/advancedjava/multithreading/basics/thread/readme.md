# Java Multithreading Basics (`advancedjava.multithreading.basics.thread`)

## 1. Core Concepts

* **Process vs Thread**:
  * **Process**: An independent executing program with its own isolated memory space (Heap, Stack, OS resources).
  * **Thread**: The smallest unit of execution inside a process. Multiple threads share the same process Heap memory but maintain their own private Call Stack and Program Counter.
* **Concurrency vs Parallelism**:
  * **Concurrency**: Managing multiple tasks at once by rapidly context-switching on one or more CPU cores (task interleaving).
  * **Parallelism**: Executing multiple tasks simultaneously at the exact same instant across multiple physical CPU cores.

---

## 2. Thread Lifecycle & States (`Thread.State`)

| State | Description | Trigger / Transition |
| :--- | :--- | :--- |
| `NEW` | Thread instance created in memory, not started yet. | `Thread t = new Thread();` |
| `RUNNABLE` | Ready to run or actively executing on the CPU. | `t.start()` |
| `BLOCKED` | Waiting to acquire an intrinsic monitor lock (`synchronized`). | Another thread holds the lock |
| `WAITING` | Paused indefinitely until explicitly signaled by another thread. | `t.join()`, `Object.wait()` |
| `TIMED_WAITING` | Paused for a specified time period. | `Thread.sleep(ms)`, `t.join(ms)` |
| `TERMINATED` | Execution finished normally or aborted due to an uncaught exception. | `run()` completes |

---

## 3. Creating & Running Threads

* **Extending `Thread`**: Subclass `java.lang.Thread`, override `run()`, and instantiate it. (Prefer `Runnable` in real apps since Java lacks multiple class inheritance).
* **`start()` vs `run()`**:
  * `t.start()`: Registers the thread with the JVM/OS scheduler, allocates a new call stack, and invokes `run()` asynchronously. Calling `start()` twice throws `IllegalThreadStateException`.
  * `t.run()`: Executes synchronously on the **current** calling thread like a normal method call—no new thread is created.

---

## 4. Thread Control Methods

* **`Thread.sleep(long ms)`**:
  * Static method that pauses the **currently executing** thread (`TIMED_WAITING`).
  * **Does not release** any locks held by the thread.
* **`t.join()` / `t.join(long ms)`**:
  * Forces the calling thread to wait until thread `t` completes (`TERMINATED`) or the timeout expires.
* **`t.interrupt()`**:
  * Sets the target thread's boolean interrupt flag (`true`).
  * If the thread is in `WAITING` or `TIMED_WAITING` (`sleep`/`join`), it wakes up immediately with `InterruptedException` (which clears the flag).
  * If actively running, the thread must poll `Thread.currentThread().isInterrupted()` to stop gracefully.

---

## 5. Daemon Threads & Priorities

* **Daemon Threads**:
  * Low-priority background service threads (e.g., Garbage Collector).
  * Must call `t.setDaemon(true)` **before** `t.start()` (otherwise throws `IllegalThreadStateException`).
  * JVM exits immediately once all **user (non-daemon)** threads finish, abruptly terminating any running daemon threads (`finally` blocks are not guaranteed to run).
* **Thread Priorities**:
  * Integer hints from `1` (`MIN_PRIORITY`) to `10` (`MAX_PRIORITY`), defaulting to `5` (`NORM_PRIORITY`).
  * **Never rely on priorities** for program correctness; thread scheduling depends entirely on the underlying OS.

---

## 6. Quick Reference: When to Use What

| Mechanism | When to Use |
| :--- | :--- |
| `start()` | Always use to launch concurrent execution on a separate call stack. |
| `sleep(ms)` | Simulating latency, polling intervals, or rate-limiting a worker. |
| `join()` | Coordinating dependencies when one thread needs another thread's result before proceeding. |
| `interrupt()` | Cooperative cancellation of long-running or blocked worker threads. |
| `setDaemon(true)` | Background housekeeping tasks (metrics, cache cleanup, heartbeats) that shouldn't block JVM shutdown. |
