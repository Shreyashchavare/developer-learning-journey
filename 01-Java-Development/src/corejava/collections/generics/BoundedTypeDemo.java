package corejava.collections.generics;

public class BoundedTypeDemo {
    // upper bound on number
    public static < T extends Number> double calculateAverage(T[] numbers) {
        double sum = 0;
        for (T number : numbers) {
            sum += number.doubleValue();// safe to invoke Number methods
        }
        return sum / numbers.length;
    }

    //Multiple bounds: class must appear before interface
    public static <T extends Number & Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }

    public static void main(String[] args) {
        Integer[] marks = {80, 90, 100};
        System.out.println("Average: " + calculateAverage(marks));
        System.out.println("Max: " + max(42, 75));
        // calculateAverage(new String[]{"A", "B"}); // Compile-time error!
    }
}
