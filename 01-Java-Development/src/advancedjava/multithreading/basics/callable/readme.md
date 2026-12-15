# `Callable` & `Future` (`advancedjava.multithreading.basics.callable`)

## 1. Core Concepts
* **`Callable<V>` (`java.util.concurrent`):** A `@FunctionalInterface` with `V call() throws Exception`. Represents an asynchronous task that computes a result and can throw checked exceptions.
* **Return Value (`<V>`):** Parameterized with a return type (e.g., `TransactionResult`, `Integer`). The computed result is returned directly from `call()`.
* **Checked Exceptions:** `call()` declares `throws Exception`, letting you propagate I/O, DB, or network exceptions cleanly without `try-catch` boilerplate inside the task.
* **`Future<V>`:** A placeholder representing the pending result of an asynchronous `Callable` task.
    * `get()` — Blocks until the task finishes and returns `V` (or throws `ExecutionException`).
    * `get(timeout, unit)` — Waits up to a timeout, throwing `TimeoutException` if still incomplete.
    * `isDone()` — Non-blocking check for task completion.
    * `cancel(true)` — Attempts to interrupt and cancel a running task.
* **`ExecutorService` Execution:** `Thread` only accepts `Runnable`. Submit `Callable` tasks via `executor.submit(callable)` to get a `Future<V>`. Always call `executor.shutdown()` so non-daemon pool threads exit.

---

## 2. `Runnable` vs. `Callable<V>`

| Feature | `Runnable` | `Callable<V>` |
| :--- | :--- | :--- |
| **Package** | `java.lang` | `java.util.concurrent` |
| **Method** | `void run()` | `V call() throws Exception` |
| **Return Value** | None (`void`) | Returns `V` |
| **Checked Exceptions** | Not allowed | Allowed (`throws Exception`) |
| **Execution** | `new Thread(r)` or `ExecutorService` | `ExecutorService` (or `FutureTask` + `Thread`) |

---

## 3. Exception Handling Flow
1. An exception thrown inside `call()` does **not** crash the calling thread immediately.
2. `Future` captures the exception internally.
3. Calling `future.get()` throws `ExecutionException`.
4. Call `e.getCause()` to unwrap and inspect the original exception from `call()`.

---

## 4. Quick Code Template

```java
ExecutorService executor = Executors.newFixedThreadPool(2);

Future<String> future = executor.submit(() -> {
    Thread.sleep(200);
    return "TXN_SUCCESS";
});

try {
    String result = future.get(); // Blocks until ready
} catch (ExecutionException e) {
    Throwable actualError = e.getCause(); // Original exception from call()
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
} finally {
    executor.shutdown();
}
```
## 5. When to Use What and Why

| Scenario | Use | Why |
| :--- | :--- | :--- |
| **Fire-and-forget work** (logging, emails, cleanup) | `Runnable` | No return value needed; works directly with `new Thread()` or `executor.execute()`. |
| **Task returns a computed result** (API response, DB fetch, payment status) | `Callable<V>` | Avoids shared mutable variables and manual locking just to pass results back. |
| **Task throws checked exceptions** (`IOException`, `SQLException`) | `Callable<V>` | Propagates exceptions cleanly to `future.get()` instead of swallowing them inside `run()`. |
| **Multiple independent tasks returning results** | `List<Callable<V>>` + `ExecutorService` | Submitting all tasks into `List<Future<V>>` before calling `get()` ensures concurrent execution. |
| **Strict SLA / timeout limit** | `future.get(timeout, unit)` | Prevents the calling thread from blocking indefinitely if an external service stalls. |
