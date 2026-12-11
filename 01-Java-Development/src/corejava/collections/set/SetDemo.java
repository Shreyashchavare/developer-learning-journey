package corejava.collections.set;

import java.util.*;

public class SetDemo {
    // Covers : Set, LinkedHashSet, Internal Working, LinkedHashSet, Comparison, Duplicate Handling
    private static void demonstrateBasicSetAndDuplicateHandling(){
        System.out.println("=== 1. HASHSET VS LINKEDHASHSET & DUPLICATE HANDLING ===");

        //HashSet (Unordered), O(1), allows 1 null
        //Internally puts ("Java", PRESENT) into a backing hashmap
        Set<String> hashSet = new HashSet<String>();
        System.out.println("Added 'Java' first time: " +  hashSet.add("Java"));
        System.out.println("Added 'Java' duplicate: " +  hashSet.add("Java"));
        hashSet.add("Spring");
        hashSet.add("Docker");
        hashSet.add(null);
        hashSet.add(null);// Second null is also ignored

        System.out.println("HashSet (Unordered):       " + hashSet);

        // LinkedHashSet: Preserves insertion order, O(1), allows 1 null
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Java");
        linkedHashSet.add("Spring");
        linkedHashSet.add("Docker");
        linkedHashSet.add("Java"); // Duplicate ignored; original position stays first
        linkedHashSet.add(null);

        System.out.println("LinkedHashSet (Ordered):   " + linkedHashSet);
        System.out.println();
    }

    // Covers TreeSet, navigableSet, SortedSet
    private static void demonstrateSortedAndNavigableSet(){
        System.out.println("=== 2. TREESET, NAVIGABLESET & SORTEDSET ===");

        //TreeSet implements NavigableSet, which extends SortedSet
        NavigableSet<Integer> scores = new TreeSet<>();
        scores.add(50);
        scores.add(10);
        scores.add(40);
        scores.add(20);
        scores.add(30);
        scores.add(30); // Duplicate ignored via compareTo() == 0

        // Null checks: scores.add(null); -> Throws NullPointerException
        System.out.println("TreeSet (Sorted Natural): " + scores);

        // --- SortedSet Methods (Range Views) ---
        SortedSet<Integer> head = scores.headSet(30);        // Strictly less than 30 -> [10, 20]
        SortedSet<Integer> tail = scores.tailSet(30);        // Greater than or equal to 30 -> [30, 40, 50]
        SortedSet<Integer> sub  = scores.subSet(20, 50);     // 20 (inclusive) to 50 (exclusive) -> [20, 30, 40]
        System.out.println("SortedSet first():         " + scores.first());
        System.out.println("SortedSet last():          " + scores.last());
        System.out.println("SortedSet headSet(30):     " + head);
        System.out.println("SortedSet tailSet(30):     " + tail);
        System.out.println("SortedSet subSet(20, 50):  " + sub);

        // --- NavigableSet Methods (Closest Matches & Polling) ---
                System.out.println("Navigable lower(30) [<]:   " + scores.lower(30));   // 20
        System.out.println("Navigable floor(25) [<=]:  " + scores.floor(25));   // 20
        System.out.println("Navigable ceiling(25)[>=]: " + scores.ceiling(25)); // 30
        System.out.println("Navigable higher(30) [>]:  " + scores.higher(30));  // 40
        System.out.println("Navigable descendingSet(): " + scores.descendingSet());

        // Polling retrieves and removes the element
        System.out.println("pollFirst() removed:       " + scores.pollFirst()); // 10
        System.out.println("pollLast() removed:        " + scores.pollLast());  // 50
        System.out.println("TreeSet after polling:     " + scores);
        System.out.println();
    }

    // Cover Custom Objects in Set
    private static void demonstrateCustomObjectInSet(){
        System.out.println("=== 3. CUSTOM OBJECTS IN SET ===");

        Employee e1 = new Employee(102, "Alice", 85000);
        Employee e2 = new Employee(101, "Bob", 92000);
        Employee e3 = new Employee(103, "Charlie", 78000);
        // Duplicate ID (102) with a different name/salary to test duplicate rejection
        Employee e4DuplicateId = new Employee(102, "Alice Updated", 99000);

        // A. HashSet uses equals() and hashCode() (based on id)
        Set<Employee> empHashSet = new HashSet<>();
        empHashSet.add(e1);
        empHashSet.add(e2);
        empHashSet.add(e3);
        boolean addedDupHash = empHashSet.add(e4DuplicateId); // false! Existing e1 is kept

        System.out.println("Duplicate added to HashSet? " + addedDupHash);
        System.out.println("HashSet Employees (size " + empHashSet.size() + "):");
        empHashSet.forEach(System.out::println);

        // B. TreeSet using Comparable (Natural order by ID)
        Set<Employee> empTreeSetNatural = new TreeSet<>();
        empTreeSetNatural.add(e1);
        empTreeSetNatural.add(e2);
        empTreeSetNatural.add(e3);
        empTreeSetNatural.add(e4DuplicateId); // Rejected because compareTo returns 0 for ID 102

        System.out.println("\nTreeSet Employees (Sorted by ID via Comparable):");
        empTreeSetNatural.forEach(System.out::println);

        // C. TreeSet using custom Comparator (Sorted by Salary descending)
        // WARNING: In TreeSet, Comparator determines equality!
        // If two employees have the same salary, a salary-only Comparator would treat them as duplicates.
        Comparator<Employee> bySalaryDescThenId = Comparator
                .comparingDouble(Employee::getSalary).reversed()
                .thenComparingInt(Employee::getId);

        Set<Employee> empTreeSetCustom = new TreeSet<>(bySalaryDescThenId);
        empTreeSetCustom.add(e1);
        empTreeSetCustom.add(e2);
        empTreeSetCustom.add(e3);

        System.out.println("\nTreeSet Employees (Sorted by Salary Desc via Comparator):");
        empTreeSetCustom.forEach(System.out::println);
    }
    public static void main(String[] args) {
        demonstrateBasicSetAndDuplicateHandling();
        demonstrateSortedAndNavigableSet();
        demonstrateCustomObjectInSet();
    }
}
