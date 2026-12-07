package corejava.collections.fundamentals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFastVsFailSafeDemo {
    public static void main(String[] args) {
        // 1. Fail-Fast Example
        List<String> failFastList =new ArrayList<>(Arrays.asList("a","b","c"));
        try {
            for(String s: failFastList) {
                if(s.equals("b")) {
                    failFastList.remove(s); // Throws ConcurrentModificationException
                }
            }
        }catch (Exception e){
            System.out.println("Fail-Fast Caught: " + e);
        }

        // 2. Fail-Safe Example
        List<String> failSafeList =new CopyOnWriteArrayList<>(Arrays.asList("a","b","c"));

        for(String s: failSafeList) {
            if(s.equals("b")) {
                failSafeList.remove(s); //Modifies a separate copy ; no exception !
            }
        }
        System.out.println("Fail-Safe result: " + failSafeList);
    }
}
