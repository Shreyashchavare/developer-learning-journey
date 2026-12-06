package modernjava.optional;


import java.util.Optional;

public class OptionalDeepDiveDemo {
    // Helper class for map() vs flatmap() demo
    static class Passport{
        private final String number;
        public Passport(String number){
            this.number = number;
        }
        public String getNumber(){return number;}
    }
    static class Person{
        private final Passport passport;
        public Person(Passport passport){this.passport = passport;}
        public Optional<Passport> getPassport(){return Optional.ofNullable(passport);}
    }
    //Helper method to demonstrate eager vs Lazy evaluation
    private static String fetchExpensiveDefault(){
        System.out.println("   [LOG] Running expensive database query for default value...");
        return "Guest_User";
    }

    public static void main(String[] args) {
        System.out.println("=== 1. CREATION METHODS ===");
        Optional<String> nonNullOpt = Optional.of("Java 21");
        Optional<String> nullableOpt = Optional.ofNullable(null); // Safe: returns empty Optional
        Optional<String> emptyOpt = Optional.empty();

        System.out.println("nonNullOpt: " + nonNullOpt);
        System.out.println("nullableOpt: " + nullableOpt);
        System.out.println("emptyOpt: " + emptyOpt);

        try {
            Optional.of(null); //Thorws NullPointerException immediately
        }catch (NullPointerException e){
            System.out.println("Optional.of(null) threw: " + e.getClass().getSimpleName());
        }

        System.out.println("\n=== 2. CHECKING PRESENCE: isPresent() vs isEmpty() ===");
        System.out.println("nonNullOpt.isPresent(): " + nonNullOpt.isPresent()); // true
        System.out.println("emptyOpt.isEmpty(): " + emptyOpt.isEmpty());// true (Java 11+)

        nonNullOpt.ifPresent(val -> System.out.println("ifPresent -> Found: " + val));

        emptyOpt.ifPresentOrElse(
                val -> System.out.println("Found: " + val),
                () -> System.out.println("ifPresentOrElse -> Value was missing, ran fallback action!")
        );

        System.out.println("\n=== 4. DEFAULT VALUES: orElse() vs orElseGet() ===");
        Optional<String> activeUser = Optional.of("Alice");

        System.out.println("Calling orElse() on a PRESENT Optional:");
        // Notice the [LOG] prints even though "Alice" is already present!
        String res1 = activeUser.orElse(fetchExpensiveDefault());
        System.out.println("Result 1: " + res1);

        System.out.println("Calling orElseGet() on a PRESENT Optional:");
        // Notice the [LOG] does NOT print because the Supplier is lazy!
        String res2 = activeUser.orElseGet(() -> fetchExpensiveDefault());
        System.out.println("Result 2: " + res2);


        System.out.println("\n=== 6. TRANSFORMING: map() vs flatMap() ===");
        Person personWithPassport = new Person(new Passport("IND-987654"));
        Person personWithoutPassport = new Person(null);

        // Using flatMap for getPassport() (which returns Optional<Passport>)
        // Using map for getNumber() (which returns String)
        String passportNum1 = Optional.of(personWithPassport)
                .flatMap(Person::getPassport)
                .map(Passport::getNumber)
                .orElse("No Passport Found");

        String passportNum2 = Optional.of(personWithoutPassport)
                .flatMap(Person::getPassport)
                .map(Passport::getNumber)
                .orElse("No Passport Found");

        System.out.println("Person 1 Passport: " + passportNum1);
        System.out.println("Person 2 Passport: " + passportNum2);

        System.out.println("\n=== 7. FILTERING: filter() ===");
        Optional<Integer> minorAge = Optional.of(16);
        Optional<Integer> adultAge = Optional.of(24);

        String check1 = minorAge
                .filter(age -> age >= 18)
                .map(age -> "Access Granted (Age: " + age + ")")
                .orElse("Access Denied: Underage");

        String check2 = adultAge
                .filter(age -> age >= 18)
                .map(age -> "Access Granted (Age: " + age + ")")
                .orElse("Access Denied: Underage");

        System.out.println("Minor check: " + check1);
        System.out.println("Adult check: " + check2);
    }

}
