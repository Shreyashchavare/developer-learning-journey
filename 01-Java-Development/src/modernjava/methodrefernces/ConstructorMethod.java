package modernjava.methodrefernces;
import java.util.function.Function;

class  Person{
    String name;
    Person(String name){this.name=name;}
}
public class ConstructorMethod {
    public static void main(String[] args) {
        // Lambda (takes input string return person object)
        Function<String,Person> creator = name -> new Person(name);

        // Method refernce (Constructor)
        Function<String, Person> creator2 = Person::new;
        Person person = creator2.apply("John");
        System.out.println(person.name);
    }
}
