# Java Stream API — Short Notes

## 1. What is a Stream?
* **Interface:** `java.util.stream.Stream<T>` (extends `BaseStream`). It is a standard interface, **not** a `@FunctionalInterface`.
* **No Storage:** Does not hold data; acts as a declarative pipeline to process elements from a source (Collections, Arrays, I/O).
* **Non-Mutating:** Does not modify the underlying data source; produces a new result.
* **Primitive Streams:** `IntStream`, `LongStream`, and `DoubleStream` exist to avoid autoboxing overhead.

---

## 2. Collection vs. Stream

| Feature | Collection | Stream |
| :--- | :--- | :--- |
| **Purpose** | Store and access data | Compute and transform data |
| **Evaluation** | Eager | Lazy |
| **Iteration** | External (`for`, `Iterator`) | Internal (handled by API) |
| **Reusability** | Reusable multiple times | Single-use (consumed once) |

---

## 3. Stream Pipeline (3 Stages)
1. **Source:** Creates the stream (`list.stream()`, `Arrays.stream()`, `Stream.of()`).
2. **Intermediate Operations:** Return a new `Stream` (`filter()`, `map()`, `flatMap()`, `sorted()`, `distinct()`). Always **lazy**.
3. **Terminal Operation:** Triggers execution and closes the stream (`collect()`, `forEach()`, `reduce()`, `count()`, `findFirst()`).

---

## 4. Lazy Evaluation
* Intermediate operations do not run when called; they only build the pipeline.
* Execution starts **only** when a terminal operation is invoked.
* Enables **short-circuiting** (`findFirst()`, `limit()`, `anyMatch()`), stopping early without processing remaining elements.

---

## 5. Internal vs. External Iteration
* **External Iteration:** Developer controls the loop step-by-step (`for`, `while`).
* **Internal Iteration:** Stream API manages iteration internally; developer only passes the behavior (lambda/method reference).

---

## 6. Sequential vs. Parallel Streams
* **Sequential (`.stream()`):** Executes on a single thread in encounter order (Default).
* **Parallel (`.parallelStream()`):** Splits data via `Spliterator` and executes concurrently using `ForkJoinPool.commonPool()`.
* **Avoid Parallel Streams when:** Dataset is small, tasks involve blocking I/O, or operations depend on strict ordering.

---

## 7. Reusability & Limitations
* **Single-Use:** Calling a terminal operation twice on the same stream throws `IllegalStateException: stream has already been operated upon or closed`.
* **Workaround:** Recreate the stream from the source or use `Supplier<Stream<T>>`.
* **Other Limitations:** Checked exceptions cannot be thrown directly in standard stream lambdas; debugging multi-step pipelines is harder than standard loops.

---

## 8. Core Operations: `filter`, `map`, and `reduce`

| Method | Operation Type | Functional Interface | Purpose | Output Size |
| :--- | :--- | :--- | :--- | :--- |
| **`filter()`** | Intermediate | `Predicate<T>` (`T -> boolean`) | Keeps elements matching a condition | $\le N$ elements |
| **`map()`** | Intermediate | `Function<T, R>` (`T -> R`) | Transforms each element into another form | $N$ elements |
| **`reduce()`** | Terminal | `BinaryOperator<T>` (`(T, T) -> T`) | Combines all elements into a single result | $1$ single value |

### A. `filter()` — Select Elements
Evaluates a `Predicate<T>` and passes only elements returning `true` downstream.
```java
List<Integer> numbers = List.of(5, 12, 8, 25, 3, 18);

List<Integer> bigNumbers = numbers.stream()
    .filter(n -> n > 10)
    .toList(); // [12, 25, 18]
```

### B. `map()` — Transform Elements
Applies a `Function<T, R>` to every element (1-to-1 mapping) without changing stream size.
```java
List<Integer> numbers = List.of(1, 2, 3, 4);

List<Integer> doubled = numbers.stream()
    .map(n -> n * 2)
    .toList(); // [2, 4, 6, 8]
```

### C. `reduce()` — Aggregate Elements
Folds the stream into a single value using an **identity** (initial value) and an **accumulator** (`BinaryOperator<T>`).
```java
List<Integer> prices = List.of(10, 20, 30, 40);

int grandTotal = prices.stream()
    .reduce(0, Integer::sum); // 100
```

### D. Complete Chained Pipeline Example
*Tip: Always place `filter()` before `map()` to avoid transforming elements that will be discarded.*
```java
record Order(int id, double amount, String status) {}

List<Order> orders = List.of(
    new Order(1, 100.0, "completed"),
    new Order(2, 50.0, "cancelled"),
    new Order(3, 200.0, "completed")
);

double totalRevenue = orders.stream()
    .filter(order -> order.status().equals("completed")) // Keep completed
    .map(order -> order.amount() * 1.10)                 // Add 10% tax
    .reduce(0.0, Double::sum);                           // Total: 330.0
```
