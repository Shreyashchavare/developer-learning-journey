# Modern Java Collection Features (Java 9 – Java 21)

**Package:** `corejava.collections.modernjava`

---

## 1. Local Variable Type Inference (`var` — Java 10)
- **What it is:** Compiler infers the static type of a **local variable** from its right-hand initializer. Still 100% statically typed.
- **Allowed:** Local variables in methods/blocks, enhanced `for` loops, traditional `for` loops, `try`-with-resources.
- **Forbidden:** Fields (instance/static), method parameters, return types, uninitialized variables (`var x;`), `null` initializers (`var x = null;`).
- **Gotcha:** `var list = new ArrayList<>();` infers `ArrayList<Object>`. Always specify the type on the right: `new ArrayList<String>()`.

---

## 2. Immutable Factory Methods (Java 9)
Create **structurally immutable** collections in a single expression. Any mutation (`add`, `remove`, `put`, `set`) throws `UnsupportedOperationException`.

| Method | Capacity | `null` Allowed? | Duplicates Allowed? | Order |
| :--- | :--- | :--- | :--- | :--- |
| `List.of(e...)` | 0–10 + varargs | No (`NPE`) | Yes | Insertion order |
| `Set.of(e...)` | 0–10 + varargs | No (`NPE`) | No (`IllegalArgumentException`) | Randomized |
| `Map.of(k, v...)` | Up to 10 pairs | No (`NPE`) | No duplicate keys (`IAE`) | Randomized |
| `Map.ofEntries(...)` | Unlimited (`Map.entry(k, v)`) | No (`NPE`) | No duplicate keys (`IAE`) | Randomized |

---

## 3. Defensive Copies (`copyOf`) vs. Unmodifiable Views
- **`Collections.unmodifiableXxx(source)` (View):** Wraps the original collection. Direct mutation throws `UnsupportedOperationException`, **but changes to `source` still mutate the wrapper**.
- **`List.copyOf()` / `Set.copyOf()` / `Map.copyOf()` (Java 10 Snapshot):**
    - Creates a true, detached, immutable copy unaffected by changes to the original source.
    - Rejects `null` elements/keys/values (`NullPointerException`).
    - **Zero-copy optimization:** If the input is already an immutable `of()`/`copyOf()` collection, it returns the exact same reference (`==`).

---

## 4. Sequenced Collections (Java 21)
Unified interfaces for collections with a well-defined encounter order.

- **`SequencedCollection<E>`** (implemented by `List`, `Deque`, `SequencedSet`):
    - `addFirst(E)`, `addLast(E)`
    - `getFirst()`, `getLast()`
    - `removeFirst()`, `removeLast()`
    - `reversed()` (returns a live reverse-ordered **view**, not a copy)
- **`SequencedSet<E>`** (implemented by `LinkedHashSet`, `TreeSet`):
    - Inherits `SequencedCollection` methods. Calling `addFirst()` on `LinkedHashSet` moves an existing element to the front; calling it on `TreeSet` throws `UnsupportedOperationException`.
- **`SequencedMap<K, V>`** (implemented by `LinkedHashMap`, `TreeMap`):
    - `firstEntry()`, `lastEntry()`
    - `putFirst(K, V)`, `putLast(K, V)` (throws `UnsupportedOperationException` on `TreeMap`)
    - `pollFirstEntry()`, `pollLastEntry()`
    - `reversed()`, `sequencedKeySet()`, `sequencedValues()`, `sequencedEntrySet()`

---

## 5. When to Use What in Real-World Applications

| Scenario / Requirement | Recommended Feature | Why |
| :--- | :--- | :--- |
| Fixed constants, lookup tables, HTTP status codes, test fixtures | `List.of()`, `Set.of()`, `Map.of()` / `Map.ofEntries()` | Concise, low memory footprint, thread-safe by immutability. |
| Returning a collection from a getter/API without exposing internal state | `List.copyOf()` / `Set.copyOf()` / `Map.copyOf()` | Prevents callers from mutating internal state and detaches from internal edits. |
| Exposing a live read-only window over a dynamically updating internal list | `Collections.unmodifiableList()` | Reflects live updates to the backing collection while blocking external writes. |
| Complex nested generics in local scope (`Map<String, List<Order>>`) | `var` | Removes redundant type declarations and improves readability. |
| Reading/modifying both ends of an ordered list, queue, or set uniformly | `SequencedCollection` (`getFirst()`, `getLast()`, `reversed()`) | Eliminates `list.get(list.size() - 1)` boilerplate and works across `List`, `Deque`, and `LinkedHashSet`. |
| LRU caches, recent-history trackers, or ordered key-value processing | `SequencedMap` (`LinkedHashMap` + `putFirst()`, `pollLastEntry()`) | Native support for promoting recent items to the front and evicting the oldest entry. |
