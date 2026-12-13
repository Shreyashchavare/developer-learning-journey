# Object Equality & Contract

Package: `corejava.collections.equality`

---

## 1. Core Concepts

### `equals(Object o)`
* Defines **logical equality** (comparing field values) rather than `Object.equals()`'s default reference equality (`==`).
* Must satisfy five rules:
    * **Reflexive**: `x.equals(x)` is `true`.
    * **Symmetric**: `x.equals(y)` equals `y.equals(x)`.
    * **Transitive**: If `x.equals(y)` and `y.equals(z)`, then `x.equals(z)`.
    * **Consistent**: Repeated calls return the same boolean if state hasn't changed.
    * **Non-null**: `x.equals(null)` always returns `false`.

### `hashCode()`
* Returns a 32-bit `int` used by hash-based collections (`HashMap`, `HashSet`) to locate the target bucket in $O(1)$ time.
* Usually computed via `Objects.hash(field1, field2, ...)`.

### The `equals()` and `hashCode()` Contract
* **Rule 1 (Mandatory)**: If `a.equals(b)` is `true`, then `a.hashCode() == b.hashCode()` **must** be `true`.
* **Rule 2 (Collisions allowed)**: If `a.hashCode() == b.hashCode()` is `true`, `a.equals(b)` is **not** required to be `true`.
* **Rule 3 (Inequality shortcut)**: If `a.hashCode() != b.hashCode()`, then `a.equals(b)` is guaranteed to be `false`.

### Mutable Keys Problem
* If a key object is mutated after insertion into a `HashMap` or `HashSet` (changing a field used in `hashCode()`), its new hash points to a different bucket.
* Subsequent `get()`, `contains()`, or `remove()` calls look in the wrong bucket, returning `null` or `false` while leaving the entry orphaned in memory (causing silent data loss and memory leaks).

---

## 2. When to Use What in Applications

| Application Scenario | Recommended Approach | Reason |
| :--- | :--- | :--- |
| **Custom domain object used as a `HashMap` key or `HashSet` item** | Override **both** `equals()` and `hashCode()` using identical business fields | Prevents duplicate logical keys and ensures reliable retrieval across distinct object instances. |
| **Creating new value-based key types (Java 16+)** | Use a Java **`record`** (e.g., `record TenantKey(String orgId, String userId) {}`) | Automatically generates immutable fields, `equals()`, `hashCode()`, and `toString()` correctly. |
| **Caching, session storage, or lookup maps** | Use **immutable keys** (`final` class, `final` fields, no setters; e.g., `String`, `UUID`, `Integer`) | Eliminates the mutable key bug and allows safely caching the computed `hashCode`. |
| **Storing mutable ORM/JPA entities in hash collections** | Key the map by an **immutable ID** (`Map<Long, User>`) or compute `equals`/`hashCode` only on an immutable natural key | Prevents entities from becoming unreachable in collections when mutable columns (like `status` or `updatedAt`) change. |
| **Tracking exact object instances in memory (e.g., serialization/ORM dirty checking)** | Use `IdentityHashMap` instead of overriding `equals()` | Compares keys strictly using `==` and `System.identityHashCode()`, ignoring custom `equals()` logic. |
