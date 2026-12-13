package corejava.collections.comparator;

public class Employee implements Comparable<Employee> {
    private  int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    // 1. Comparable & 4. Natural Ordering (Default sort by ID ascending)
    @Override
    public int compareTo(Employee employee) {
        return Integer.compare(this.id, employee.id);
    }
    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s', dept='%s', salary=%.2f}",
                id, name, department, salary);
    }
}

