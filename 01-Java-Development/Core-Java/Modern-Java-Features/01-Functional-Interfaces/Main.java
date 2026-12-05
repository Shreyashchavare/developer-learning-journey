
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
        System.out.println("\n --- Consumer Examples ---");

        //1. Define Individual Consumer
        Consumer<Employee> printName = emp ->
                System.out.println("Employee: " + emp.getName());
        Consumer<Employee> printBonusStatus = emp -> {
            if(eligible.test(emp)) {
                System.out.println(" -> Status: Eligible for IT Bonus! ");
            }else{
                System.out.println(" -> Status: Not Eligible for IT Bonus! ");
            }
        };

        //2. Demonstrate accept() on a single employee
        System.out.println("Single check using accept():");
        printName.accept(employees.get(0));
        printBonusStatus.accept(employees.get(0));

        //3. Demonstrate .andThen()
        System.out.println("\nChained check using andThen() on all employees:");
        Consumer<Employee> fullEmployeeReport = printName.andThen(printBonusStatus);

        employees.forEach(fullEmployeeReport);


        // Function => Transform data (Input T -> Output R)
        /*
        R apply(T t)                        Applies this function to the given argument.
        default Function andThen(after)     Executes current function first, then the 'after' function.
        default Function compose(before)    Executes 'before' function first, then the current function.
        static Function identity()          Returns a function that always returns its input argument.
         */


        System.out.println("--- Function Examples ---");

        //1. Basic apply()
        Function<Employee, String> getName = emp -> emp.getName();
        System.out.println("First Employee Name: " +  getName.apply(employees.get(0)));

        //2. Transform Object to Calculation
        }
}