package corejava.collections.set;

import java.util.Objects;

public class Employee implements Comparable<Employee>{
    private final int id;
    private final String name;
    private final double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId() {return id;}
    public String getName() {return name;}
    public double getSalary() {return salary;}

    // Required for HashSet and LinkedHashSet duplicates detection
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id; // Uniqueness determined by ID
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public int compareTo(Employee o) {
        return Integer.compare(this.id, o.id);
    }
    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name  + "', salary=" + salary + '}';
    }
}
