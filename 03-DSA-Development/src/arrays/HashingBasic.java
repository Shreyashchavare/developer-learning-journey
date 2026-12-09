package arrays;

import java.util.HashMap;
import java.util.Map;

public class HashingBasic {
    //Most frequent element
    public static int mostFrequentElement(int[] arr, int n){
        if(n == 0 || arr == null || arr.length == 0){
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        Map<Integer, Integer> map = new HashMap<>();

        int maxCount = 0;
        int mostFrequent = arr[0];
        for(int element: arr){
            map.put(element, map.getOrDefault(element, 0) + 1);
            if(map.get(element) > maxCount){
                maxCount = map.get(element);
                mostFrequent = element;
            }
        }
        return mostFrequent;
    }

    //Second most frequent element
    public static int secondMostFrequentElement(int[] arr, int n){
        if(n < 2 || arr == null || arr.length == 0){
            return -1;
        }
        Map<Integer, Integer> map = new HashMap<>();

        for(int element: arr){
            map.put(element, map.getOrDefault(element, 0) + 1);
        }

        int maxFreq = 0, secondMaxFreq = Integer.MIN_VALUE;
        int maxElem=  -1, secondMaxElem = -1;

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int currentElem = entry.getKey();
            int currentFreq = entry.getValue();
            if(currentFreq > maxFreq){
                secondMaxFreq = maxFreq;
                secondMaxElem = maxElem;

                maxFreq = currentFreq;
                maxElem = currentElem;
            }else if(currentFreq > secondMaxFreq && currentFreq < maxFreq){
                secondMaxFreq = currentFreq;
                secondMaxElem = currentElem;
            }
        }
        return secondMaxElem;
    }

    //Most and Least frequent elements sum
    public static int mostAndLeastFrequentSum(int[] arr, int n){
        if(n == 0 || arr == null || arr.length == 0){
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        Map<Integer, Integer> map = new HashMap<>();

        int maxCount = 0, minCount = 0;
        int mostFrequent = arr[0], leastFrequent = arr[0];
        for(int element: arr){
            map.put(element, map.getOrDefault(element, 0) + 1);
            if(map.get(element) > maxCount){
                maxCount = map.get(element);
                mostFrequent = element;
            }
            if(map.get(element) < minCount){
                minCount = map.get(element);
                leastFrequent =  element;
            }
        }
        return mostFrequent + leastFrequent;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,3,1,2,2,1,2};
        int n = arr.length;

        //Most frequent element
        System.out.println(mostFrequentElement(arr, n));
        //Second most frequent element
        System.out.println(secondMostFrequentElement(arr, n));
        //Most and Least frequent elements sum
        System.out.println(mostAndLeastFrequentSum(arr, n));
    }
}
