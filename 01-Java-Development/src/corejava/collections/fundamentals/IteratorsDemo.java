package corejava.collections.fundamentals;

import java.util.*;

public class IteratorsDemo {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>(Arrays.asList("C","Java","Python","Ruby","Golang"));


        // 1. Iterator (Forward only + safe removal)
        Iterator<String> itr = languages.iterator();
        while(itr.hasNext()){
            if(itr.next().equals("Ruby")){
                itr.remove(); //Safely removes Ruby
            }
        }


        // 2. ListIterator (Bi-directional + modification)
        ListIterator<String> listItr = languages.listIterator();
        while (listItr.hasNext()) {
            String lang = listItr.next();
            if (lang.equals("Java")) {
                listItr.set("Modern Java"); // Replaces element
                listItr.add("Kotlin");       // Inserts right after
            }
        }

        System.out.println("Updated List: " + languages); // [C, Modern Java, Kotlin, Python]
        // Traverse backwards
        System.out.print("Reverse: ");
        while (listItr.hasPrevious()) {
            System.out.print(listItr.previous() + " ");
        }
    }
}
