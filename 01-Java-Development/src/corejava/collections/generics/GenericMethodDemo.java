package corejava.collections.generics;

public class GenericMethodDemo {
    public static <T> void printArray(T[] elements) {
        for (T element : elements) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static <T> T getFirst(T[] elements) {
        return (elements == null || elements.length == 0) ? null : elements[0];
    }

    public static void main(String[] args) {
        String[] skills = {"Java", "Spring", "SQL"};
        Integer[] scores = {95, 88, 92};

        printArray(skills);
        printArray(scores);
        System.out.println("First skill: " + getFirst(skills));
    }
}
