# Java 8 Functional Interfaces – Quick Notes

**Package:** `java.util.function`  
**What is it?** An interface with **only 1 abstract method**. We use **Lambda Expressions (`->`)** to write code for them easily.

---

## 1. The 4 Main Interfaces

| Interface | Input | Output | Method to Call | Simple Meaning |
| :--- | :--- | :--- | :--- | :--- |
| **Supplier\<T\>** | Nothing | `T` | `get()` | **Gives** data (Factory) |
| **Predicate\<T\>** | `T` | `boolean` | `test(T)` | **Checks** true/false (Filter) |
| **Function\<T, R\>** | `T` | `R` | `apply(T)` | **Changes** `T` into `R` (Converter) |
| **Consumer\<T\>** | `T` | Nothing | `accept(T)` | **Uses** data (Print / Save) |

---

## 2. Easy Examples (Using `Employee`)

### 1. Supplier (Create Data)
Takes nothing, returns an object.
```java
Supplier<Employee> defaultEmp = () -> new Employee(0, "Guest", "IT", 20000);
Employee emp = defaultEmp.get(); // Calls the supplier
```

### 2. Predicate (Check Condition)
Takes an object, returns `true` or `false`.
```java
Predicate<Employee> highSalary = e -> e.getSalary() > 30000;
boolean result = highSalary.test(emp); // false
```
* **Extra methods:** `.and()`, `.or()`, `.negate()`

### 3. Function (Transform Data)
Takes one type (`Employee`), returns another type (`String`).
```java
Function<Employee, String> getName = e -> e.getName().toUpperCase();
String name = getName.apply(emp); // "GUEST"
```
* **Extra methods:** `.andThen()`, `.compose()`

### 4. Consumer (Do an Action)
Takes an object, does something with it, returns nothing (`void`).
```java
Consumer<Employee> printEmp = e -> System.out.println(e);
printEmp.accept(emp); // Prints employee details
```
* **Extra method:** `.andThen()`

---

## 3. Using All 4 Together (Stream Example)

```java
// 1. Supplier gives the list
// 2. Predicate filters the list
// 3. Function changes Employee to Name
// 4. Consumer prints each Name

employeeSupplier.get().stream()
    .filter(highSalary)      // Predicate
    .map(getName)            // Function
    .forEach(printEmp);      // Consumer
```

---

## 4. Quick Points to Remember
* **No `BiSupplier`:** Java methods can only return 1 value, so there is no `BiSupplier`. (Only `BiPredicate`, `BiFunction`, `BiConsumer` exist for 2 inputs).
* **`andThen` vs `compose` (in Function):**
    * `f1.andThen(f2)` -> Runs `f1` first, then `f2`.
    * `f1.compose(f2)` -> Runs `f2` first, then `f1`.
* **Where Java uses them:**
    * `Optional.orElseGet(Supplier)`
    * `List.removeIf(Predicate)`
    * `Stream.map(Function)`
    * `List.forEach(Consumer)`
