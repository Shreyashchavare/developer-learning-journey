package arrays.sorting;

import java.util.Arrays;

public class RecursiveInsertionSort {
    public static void recursiveInsertionSort(int[] arr, int n) {
        if(n <= 1)
            return;

        recursiveInsertionSort(arr, n - 1);
        int key = arr[n - 1];
        int j = n - 2;

        while(j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 3, 8, 9, 1, 7, 6, 4};
        recursiveInsertionSort(arr, arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
