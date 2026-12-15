# Java `CompletableFuture` — Quick Revision Notes

## 1. Core Concepts & Creation

* **`CompletableFuture<T>`**: Implements `Future<T>` and `CompletionStage<T>`. Enables non-blocking, callback-driven asynchronous pipelines without calling blocking `Future.get()`.
* **`runAsync(Runnable)`**: Runs a background task that returns **no value** (`CompletableFuture<Void>`).
* **`supplyAsync(Supplier<T>)`**: Runs a background task that **returns a value** (`CompletableFuture<T>`).
* **Custom `Executor`**: By default, async tasks use `ForkJoinPool.commonPool()` (shared across the JVM, meant for CPU-bound work). Always pass a custom `Executor` (or `Executors.newVirtualThreadPerTaskExecutor()` in Java 21) for blocking I/O (DB/API calls).
* **Sync vs. Async Callbacks (`thenApply` vs. `thenApplyAsync`)**:
    * **Non-async (`thenApply`)**: Runs on the thread that completed the previous stage (or the caller thread if already done). Low overhead for fast in-memory transforms.
    * **Async (`thenApplyAsync`)**: Re-submits the stage to an executor. Use when the callback itself performs heavy or blocking work.

---

## 2. Chaining & Combining Methods

| Method | Input -> Output | Purpose |
| :--- | :--- | :--- |
| **`thenApply(fn)`** | `T -> U` | Transforms a result synchronously. |
| **`thenAccept(consumer)`** | `T -> Void` | Consumes the result (logging, saving) at the end of a chain. |
| **`thenRun(runnable)`** | `() -> Void` | Executes a post-action without accessing the previous result. |
| **`thenCompose(fn)`** | `T -> CompletableFuture<U>` | Chains a **dependent** async task (flat-maps to avoid `CompletableFuture<CompletableFuture<U>>`). |
| **`thenCombine(other, fn)`** | `(T, U) -> V` | Runs two **independent** futures in parallel and merges both results. |
| **`allOf(f1, f2, ...)`** | `CompletableFuture<?>... -> Void` | Waits until **all** given futures complete. |
| **`anyOf(f1, f2, ...)`** | `CompletableFuture<?>... -> Object` | Completes as soon as the **fastest** future finishes. |

---

## 3. Exception Handling

| Method | Signature | Behavior |
| :--- | :--- | :--- |
| **`exceptionally(fn)`** | `Throwable -> T` | Runs **only on failure**; provides a fallback value to recover the pipeline. |
| **`handle(fn)`** | `(T, Throwable) -> U` | Runs **always** (success or failure); transforms the value or recovers from an exception. |
| **`whenComplete(action)`** | `(T, Throwable) -> void` | Runs **always** for side effects (metrics/logging); passes the original result or error downstream unchanged. |

---

## 4. When to Use What & Why

| Scenario | Use This | Why |
| :--- | :--- | :--- |
| Fire-and-forget background job (e.g., audit log, email) | `runAsync(task, executor)` | No return value is needed; avoids blocking the main request thread. |
| Fetch data asynchronously (e.g., API/DB call) | `supplyAsync(task, executor)` | Produces a typed result (`CompletableFuture<T>`) for downstream stages. |
| Blocking I/O in Java 21 | `Executors.newVirtualThreadPerTaskExecutor()` | Prevents starving `ForkJoinPool.commonPool()` and scales to thousands of concurrent I/O calls. |
| Fast in-memory data mapping (e.g., DTO conversion) | `thenApply(...)` | Avoids unnecessary thread context-switching overhead. |
| Next step requires calling another async method | `thenCompose(...)` | Flattens nested futures cleanly (like `Stream.flatMap`). |
| Two tasks do not depend on each other (e.g., Profile + Orders) | `thenCombine(...)` | Executes both concurrently and combines results once both finish. |
| Wait for N tasks of different types to complete | `allOf(...)` | Synchronizes completion across multiple heterogeneous futures. |
| Query redundant mirrors/caches for fastest answer | `anyOf(...)` | Reduces tail latency by taking whichever response arrives first. |
| Recover with a default/fallback value on error | `exceptionally(...)` | Keeps the pipeline alive by substituting a safe fallback value. |
| Log/record metrics without altering success or error | `whenComplete(...)` | Observes outcome transparently while preserving exceptions for callers. |
| Transform result or map error into a custom response | `handle(...)` | Single callback handles both normal completion and recovery. |
