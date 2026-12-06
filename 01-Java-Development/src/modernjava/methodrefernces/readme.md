# Java Method References (`::`)

Method references are a shorthand syntax for lambda expressions that simply call an existing method. They eliminate boilerplate parameter names and make functional code read like plain English.

> **Core Rule:** Method references **only work with Functional Interfaces** (interfaces with a single abstract method). Creating a reference defines *what* to call, while invoking the interface method (e.g., `.get()`, `.apply()`, `.accept()`) executes it.

---

## 1. The Four Types of Method References

| Type | Syntax | Lambda Equivalent | Method Reference |
| :--- | :--- | :--- | :--- |
| **Static Method** | `ClassName::staticMethod` | `s -> Integer.parseInt(s)` | `Integer::parseInt` |
| **Particular Object** | `object::instanceMethod` | `x -> System.out.println(x)` | `System.out::println` |
| **Arbitrary Object** | `ClassName::instanceMethod` | `s -> s.toUpperCase()` | `String::toUpperCase` |
| **Constructor** | `ClassName::new` | `() -> new ArrayList<>()` | `ArrayList::new` |

### Quick Breakdown
* **Static Method (`ClassName::staticMethod`):** Forwards arguments directly to a `static` method.
* **Particular Object (`object::instanceMethod`):** Calls a method on a **specific, pre-existing object** instance.
* **Arbitrary Object (`ClassName::instanceMethod`):** Calls an instance method on **whichever object is passed in at runtime** as the first parameter (the receiver).
* **Constructor (`ClassName::new`):** Instantiates a new object. The compiler matches the constructor signature to the functional interface.

---

## 2. Constructor References with `Supplier` & `Function`

* **No-Arg Constructor (`Supplier<T>`):** Ideal for lazy initialization or factory patterns.
  ```java
  Supplier<List<String>> listFactory = ArrayList::new;
  List<String> list = listFactory.get(); // Constructor runs here
  ```

* **Parameterized Constructor (`Function<T, R>`):** Passes arguments into the constructor.
  ```java
  class Person {
      String name;
      Person(String name) { this.name = name; }
  }

  Function<String, Person> creator = Person::new;
  Person p = creator.apply("John"); // Calls new Person("John")
  ```

---

## 3. Lambda vs. Method Reference

| Feature | Lambda Expression | Method Reference |
| :--- | :--- | :--- |
| **Use Case** | Transforming data, multi-step logic, or modifying arguments (`n -> n * 2`). | Pure pass-through calls to an existing method (`User::getEmail`). |
| **Clarity** | Best when parameter names clarify intent or logic needs inline expressions. | Best in Stream pipelines to reduce visual clutter. |
