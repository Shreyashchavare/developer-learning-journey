
import java.util.*;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

                new Employee(1, "Rahul", "IT", 45000),
                new Employee(2, "Priya", "HR", 25000),
                new Employee(3, "Amit", "IT", 55000),
                new Employee(4, "Sneha", "Finance", 35000),
                new Employee(5, "Rohan", "IT", 28000)
        );

        // Predicate: Check salary
        Predicate<Employee> highSalary =
                emp -> emp.getSalary() > 30000;
        /*
        test()	    Check a condition
        and()	    Combine conditions using AND
        or()	    Combine conditions using OR
        negate()	Reverse a condition
        isEqual()	Create a predicate using equality comparison
         */


        // Test employees
        System.out.println("Salary > 30000 :");
        for (Employee emp : employees) {

            if (highSalary.test(emp)) {

                System.out.println(emp);
            }
        }

        // AND and Test
        System.out.println("\nSalary > 30000 and depatrment IT:");
        Predicate<Employee> isIT =
                emp -> emp.getDepartment().equals("IT");


        Predicate<Employee> eligible =
                isIT.and(highSalary);

        employees.stream()
                .filter(eligible)
                .forEach(System.out::println);

        // Negate
        System.out.println("\nDepartment is not IT:");
        Predicate<Employee> notIT =
                isIT.negate();
        employees.stream()
                .filter(notIT)
                .forEach(System.out::println);

        // isEqual
        System.out.println("\nString isEqual to java: ");
        Predicate<String> isJava =
                Predicate.isEqual("Java");

        System.out.println(isJava.test("Java"));
        System.out.println(isJava.test("Python"));

        // Consumer => Take action
        /*
        void    accept(T t)     Performs this operation on the given argument.
        default Consumer<T>     andThen(Consumer<? super T> after)      Returns a composed Consumer that performs, in sequence, this operation followed by the after operation.
         */
        Consumer<Employee> isEligible = Consumer.accept()
    }
}
