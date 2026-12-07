package corejava.collections.fundamentals;

import java.util.*;

// Implementing Comparable defines natural sorting order (by ID)
class Employee implements Comparable<Employee> {
    int id;
    String name;
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public int compareTo(Employee o) {
        return Integer.compare(this.id, o.id);
    }
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + "]";
    }
}
public class ComparableDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(102, "Alex"));
        employees.add(new Employee(101, "Bob"));
        employees.add(new Employee(103, "Carl"));

        //Uses Employees compareTo() method
        Collections.sort(employees);
        System.out.println("Sorted by ID:" + employees);

        // SortedSet (TreeSet) automatically uses Comparable to keep elements sorted
        Set<Employee> employeesSet = new TreeSet<>(employees);
        System.out.println("Tree set:" + employeesSet);
    }
}
