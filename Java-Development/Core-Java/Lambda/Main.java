
import java.time.LocalDate;
import java.util.*;
import java.util.function.*;

public class Main {
    // Traditional method
    public static void printPersonsOlderThan(
            List<Person> roster, int age) {

        for (Person p : roster) {

            if (p.getAge() >= age) {
                p.printPerson();
            }
        }
    }

    // Within the range traditional method
    public static void printPersonsWithinAgeRange(
            List<Person> roster, int low, int high) {

        for (Person p : roster) {

            if (p.getAge() >= low &&
                    p.getAge() < high) {

                p.printPerson();
            }
        }
    }

    public static void printPersons(
            List<Person> roster,
            CheckPerson tester) {

        for (Person p : roster) {

            if (tester.test(p)) {

                p.printPerson();
            }
        }
    }

    // Predicate, Consumer, and Function
    public static void processPersons(

            List<Person> roster,

            Predicate<Person> tester,

            Function<Person, String> mapper,

            Consumer<String> block) {

        for (Person p : roster) {

            // Step 1: Check condition
            if (tester.test(p)) {

                // Step 2: Extract email
                String data = mapper.apply(p);

                // Step 3: Perform action
                block.accept(data);
            }
        }
    }


    public static <X, Y> void processElements(

            Iterable<X> source,

            Predicate<X> tester,

            Function<X, Y> mapper,

            Consumer<Y> block) {

        for (X element : source) {

            if (tester.test(element)) {

                Y data = mapper.apply(element);

                block.accept(data);
            }
        }
    }


    public static void main(String[] args) {

        List<Person> roster = new ArrayList<>();

        roster.add(new Person(
                "Rahul",
                LocalDate.of(2000, 5, 10),
                Person.Sex.MALE,
                "rahul@gmail.com"
        ));

        roster.add(new Person(
                "Priya",
                LocalDate.of(2003, 8, 15),
                Person.Sex.FEMALE,
                "priya@gmail.com"
        ));

        roster.add(new Person(
                "Amit",
                LocalDate.of(1998, 2, 20),
                Person.Sex.MALE,
                "amit@gmail.com"
        ));

        roster.add(new Person(
                "Sneha",
                LocalDate.of(2001, 11, 5),
                Person.Sex.FEMALE,
                "sneha@gmail.com"
        ));
        // M - 1: Traditional Method
            System.out.println("\nM1: Older than 25");
            printPersonsOlderThan(roster, 25);

        // M - 2: Tradtional method for within the range
            System.out.println("\nM2: Age between 20 and 30");
            printPersonsWithinAgeRange(roster, 20, 30);

        // M - 3: Functional Interface
            System.out.println("\nM3: Functional interface implementation");
            printPersons(roster, new CheckMalePerson());

        // M - 4: Anonymous Class
            System.out.println("\nM4: Anonymous class");
            printPersons(roster, new CheckPerson(){
                @Override
                public boolean test(Person p ){
                    return p.getGender() == Person.Sex.MALE;
                }
            });

        // M - 5 : Lambda Expression
            System.out.println("\nM5: Lambda expression");
        printPersons(
                roster,
                p -> p.getGender() == Person.Sex.MALE
        );

        // M - 6 : Functional interface
            System.out.println("\nM6: Predicate");
            Predicate<Person> isMale =
                    p -> p.getGender() == Person.Sex.MALE;

            for (Person p : roster) {
                if (isMale.test(p)) {
                    p.printPerson();
                }
            }


        // M - 7 : Predicate, Consumer and Function
            System.out.println("\nM7: Predicate, Function, Consumer");
        processPersons(

                roster,

                // Predicate: Filter male users aged 18-25
                p -> p.getGender() == Person.Sex.MALE
                        && p.getAge() >= 18
                        && p.getAge() <= 25,

                // Function: Extract email
                p -> p.getEmailAddress(),

                // Consumer: Print email
                email -> System.out.println(email)
        );

        // M - 8 : Generics
            System.out.println("\nM8: Generic method");
        processElements(
                roster,
                p -> p.getGender() == Person.Sex.MALE,
                p -> p.getEmailAddress(),
                email -> System.out.println(email)
        );

        // M - 9 : Stream API
            System.out.println("\nM9: Stream API");
        roster.stream()

                // Filter male users aged 18-25
                .filter(p ->
                        p.getGender() == Person.Sex.MALE
                                && p.getAge() >= 18
                                && p.getAge() <= 25
                )

                // Extract email addresses
                .map(p -> p.getEmailAddress())

                // Print emails
                .forEach(email ->
                        System.out.println(email)
                );


    }
}
