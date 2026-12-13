# Sorting and Comparison (`corejava.collections.comparator`)

## 1. Core Concepts
* **Comparable (`java.lang.Comparable<T>`):** Implemented *inside* the domain class to define its single **natural ordering** via `compareTo(T o)`.
* **Comparator (`java.util.Comparator<T>`):** Functional interface implemented *outside* the domain class to define **custom sorting** strategies via `compare(T o1, T o2)`.
* **Natural Ordering:** The default sort order of a class (e.g., `String` alphabetically, `Integer` numerically, `Employee` by ID). Used automatically by `Collections.sort(list)` and `TreeSet`.
* **Custom Sorting:** Secondary or alternative sort orders (e.g., sorting `Employee` by salary or department) passed to `list.sort(comparator)` or `new TreeSet<>(comparator)`.
* **Lambda-based Comparator:** Replaces verbose anonymous classes: `(e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary())`.
* **Method References:** Uses Java 8+ factory methods like `Comparator.comparing(Employee::getName)` or primitive variants (`comparingInt`, `comparingDouble`, `comparingLong`) to avoid autoboxing.
* **Chained Sorting:** Multi-level tie-breaking using `.thenComparing(...)` (e.g., sort by Department, then Salary, then Name).
* **Reverse Sorting:** Flips any comparator using `.reversed()`, or flips natural ordering using `Comparator.reverseOrder()`.

---

## 2. `compareTo()` vs `compare()`

| Feature | `compareTo(T o)` | `compare(T o1, T o2)` |
| :--- | :--- | :--- |
| **Interface** | `Comparable<T>` (`java.lang`) | `Comparator<T>` (`java.util`) |
| **Parameters** | 1 (`this` vs `o`) | 2 (`o1` vs `o2`) |
| **Where Defined** | Inside the target class | External class, lambda, or method reference |
| **Sort Orders** | Single (Natural order only) | Multiple (Unlimited custom orders) |
| **Return Logic** | `< 0` (`this < o`), `0` (equal), `> 0` (`this > o`) | `< 0` (`o1 < o2`), `0` (equal), `> 0` (`o1 > o2`) |

---

## 3. Quick Syntax Cheatsheet

```java
// 1. Natural Ordering (inside Employee class)
public int compareTo(Employee other) {
    return Integer.compare(this.id, other.id);
}

// 2. Lambda Comparator
Comparator<Employee> bySalary = (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary());

// 3. Method Reference (Preferred)
Comparator<Employee> byName = Comparator.comparing(Employee::getName);

// 4. Chained Sorting (Multi-field)
Comparator<Employee> multiSort = Comparator
        .comparing(Employee::getDepartment)
        .thenComparingDouble(Employee::getSalary)
        .thenComparing(Employee::getName);

// 5. Reverse Sorting
list.sort(Comparator.comparingDouble(Employee::getSalary).reversed()); // Custom reverse
list.sort(Comparator.reverseOrder()); // Natural reverse

// 6. Null-Safe Sorting
list.sort(Comparator.comparing(Employee::getName, Comparator.nullsLast(String::compareTo)));
