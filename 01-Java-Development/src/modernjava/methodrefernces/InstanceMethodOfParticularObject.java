package modernjava.methodrefernces;

import java.util.Arrays;
import java.util.List;

class Printer{
    public void printUpper(String text){
        System.out.println(text.toUpperCase());
    }
}
public class InstanceMethodOfParticularObject {
    public static void main(String[] args) {
        Printer printer = new Printer();// Specific object instance
        List<String> words = Arrays.asList("Hello", "World");

        //Lambda
        words.forEach(word -> printer.printUpper(word));

        // Method reference(Particular Object)
        words.forEach(printer::printUpper);

    }
}
