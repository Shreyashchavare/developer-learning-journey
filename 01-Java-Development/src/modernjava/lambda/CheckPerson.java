package modernjava.lambda;

@FunctionalInterface
interface CheckPerson {
    boolean test(Person p);
}