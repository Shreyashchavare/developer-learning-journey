package corejava.collections.generics;

import java.util.ArrayList;
import java.util.List;

public class WhyGenericsDemo {


        public static void main(String[] args) {
            // Without Generics (Raw Type) - Unsafe
            List rawList = new ArrayList<>();
            rawList.add("Java");
            rawList.add(100); // Compiles fine, fails at runtime
            // String str = (String) rawList.get(1); // Throws ClassCastException!

            // With Generics - Safe
            List<String> safeList = new ArrayList<>();
            safeList.add("Java");
            // safeList.add(100); // Compile-time error!
            String str = safeList.get(0); // No cast needed
            System.out.println("Retrieved: " + str);

    }

}
