package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class UnionOfTwoSortedArrays {
    public static int[] unionOfTwoSortedArrays(int[] arr1, int[] arr2) {
        int i =0;
        int j =0;

        ArrayList<Integer> union = new ArrayList<>();
        while(i<arr1.length && j<arr2.length){
            if(arr1[i] <= arr2[j]){
                if(union.isEmpty() || union.get(union.size()-1) != arr1[i]){
                    union.add(arr1[i]);
                }
                i++;
            }else {
                if(union.isEmpty() || union.get(union.size()-1) != arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
            }
        }

        while (i <  arr1.length){
            if(union.isEmpty() || union.get(union.size()-1) != arr1[i]){
                union.add(arr1[i]);
            }
            i++;
        }

        while (j <  arr2.length){
            if(union.isEmpty() || union.get(union.size()-1) != arr2[j]){
                union.add(arr2[j]);
            }
            j++;
        }
        return union.stream().mapToInt(Integer::intValue).toArray();
    }
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5,6,7,8,9};
        int[] arr2 = {1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(unionOfTwoSortedArrays(arr1,arr2)));
    }
}
