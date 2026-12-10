package arrays.sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int[] arr, int n){
        for(int i = 1; i < n; i++){
            int key = arr[i];
            int j = i-1;
            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
                arr[j+1] = key;
            }
        }

    }

    public static void main(String[] args) {
        int[] arr = new int[]{9, 2, 6, 1, 8, 4, 7, 5};
        insertionSort(arr, arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
