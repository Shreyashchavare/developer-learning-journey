package corejava.collections.fundamentals;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionBasicDemo {
    public static void main(String[] args) {
        //Collection reference to hold arrayList
        Collection<String> techStack =new ArrayList<>();

        //Collection interface methods
        techStack.add("java");
        techStack.add("Spring Boot");
        techStack.add("Docker");

        System.out.println("Size of tech stack: " + techStack.size());// 3
        System.out.println("Contains java? " + techStack.contains("java"));

        // ForEach works because Collections extends Iterable
        for(String s: techStack){
            System.out.println("Tech:" + s);
        }
    }
}
