package corejava.collections.comparator;

import java.util.*;

public class SortingDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(103, "Rohan", "IT", 75000),
                new Employee(101, "Ananya", "HR", 65000),
                new Employee(104, "Vikram", "IT", 90000),
                new Employee(102, "Priya", "IT", 75000)
        ));
        // Natural ordering (uses Employee.compareTo() -> sort by id)
        Collections.sort(employees);
        System.out.println("1. Natural Ordering (by ID): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Custom sorting (Traditional Anonymous Class by Name)
        Comparator<Employee> nameComparator = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };
        Collections.sort(employees, nameComparator);
        System.out.println("\n2. Natural Ordering (by Name): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Lambda Comparator(by salary ascending)
        Comparator<Employee> salaryLambda = (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary());
        employees.sort(salaryLambda);
        System.out.println("\n3. Natural Ordering (by Salary): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // 7. Method References (using Comparator.comparing)
        employees.sort(Comparator.comparing(Employee::getName));
        System.out.println("\n4. Method Reference (by Name): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // 8. Chained Sorting (Department -> Salary -> Name)
        Comparator<Employee> chainedComparator = Comparator
                .comparing(Employee::getDepartment)
                .thenComparingDouble(Employee::getSalary)
                .thenComparing(Employee::getName);
        employees.sort(chainedComparator);
        System.out.println("\n5. Chained Sorting (Dept -> Salary -> Name): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // 9. Reverse Sorting (Highest Salary first)
        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("\n6. Reverse Sorting (Salary Descending): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Bonus: Reverse Natural Ordering (ID Descending)
        employees.sort(Comparator.reverseOrder());
        System.out.println("\n7. Reverse Natural Ordering (ID Descending): ");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}