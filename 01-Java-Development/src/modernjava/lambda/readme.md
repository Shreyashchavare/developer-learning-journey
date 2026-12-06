# Java 8 Lambda Expressions – Quick Notes

**What is it?** An **anonymous function** (a method with no name, no return type, and no access modifier).  
**Why use it?** To write clean, short code and implement **Functional Interfaces** without creating extra classes.

---

## 1. Basic Syntax

```java
(parameters) -> { body }
```

* **`()`** : Input parameters (can be empty if no input).
* **`->`** : Arrow token (connects parameters to the body).
* **`{}`** : Code to execute.

---

## 2. Old Way vs. Lambda Way

### Without Lambda (Anonymous Inner Class)
```java
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("Running task...");
    }
};
```

### With Lambda (Clean & Short)
```java
Runnable r = () -> System.out.println("Running task...");
```

---

## 3. Lambda Syntax Rules (Shortcuts)

| Rule | Example | Shortcut Version |
| :--- | :--- | :--- |
| **No parameters** | `() -> System.out.println("Hi")` | Must keep empty `()` |
| **1 parameter** | `(e) -> e.getSalary() > 30000` | `e -> e.getSalary() > 30000` *(drop `()`)* |
| **2+ parameters** | `(int a, int b) -> a + b` | `(a, b) -> a + b` *(drop data types)* |
| **1 line of code** | `e -> { return e.getName(); }` | `e -> e.getName()` *(drop `{}` and `return`)* |
| **Multiple lines** | `e -> { double b = e.getSalary() * 0.1; return b; }` | Must keep `{}` and `return` |

---

## 4. Easy Examples (Using `Employee`)

### 1. Sorting a List (`Comparator`)
```java
// Sort employees by salary (Low to High)
employees.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
```

### 2. Looping a List (`forEach`)
```java
// Print every employee
employees.forEach(e -> System.out.println(e.getName()));
```

### 3. Removing Items (`removeIf`)
```java
// Remove employees with salary less than 30000
employees.removeIf(e -> e.getSalary() < 30000);
```

---

## 5. Quick Points to Remember
* **Works ONLY with Functional Interfaces:** A lambda can only be used where an interface has **1 abstract method** (e.g., `Predicate`, `Consumer`, `Runnable`, `Comparator`).
* **Effectively Final Rule:** Inside a lambda, you can use local variables from outside, **only if** their value never changes.
  ```java
  double bonus = 5000; // Effectively final (never modified)
  employees.forEach(e -> System.out.println(e.getSalary() + bonus));
  ```
* **Method Reference (`::`) Shortcut:** If a lambda just calls an existing method, shorten it even further:
    * Lambda: `e -> System.out.println(e)`
    * Method Reference: `System.out::println`
