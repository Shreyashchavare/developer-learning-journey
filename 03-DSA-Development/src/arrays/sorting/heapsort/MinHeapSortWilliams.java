package arrays.sorting.heapsort;

import java.util.Arrays;

public class MinHeapSortWilliams {
    public static void WilliamMaxheapSort(int[] arr){
        int n = arr.length;

        //1. Build Max-Heap using William's top down Method - O(n log n)
        for ( int i = 1; i < n; i++){
            siftUp(arr, i);
        }

        // Extract element one by one
        for (int i = n - 1; i > 0; i--){
            swap(arr, 0, i);
            siftDown(arr, i, 0);
        }
    }


    // Swap method
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    // Supporting method for heap max (siftUp, siftDown)
    private static void siftUp(int[] arr, int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (arr[i] < arr[parent]) {
                swap(arr, i, parent);
                i = parent;
            }else  {
                break;
            }
        }
    }
    private static void siftDown(int[] arr, int n, int i) {
        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }
        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }
        if (smallest != i) {
            swap(arr, i, smallest);
            siftDown(arr, n, smallest);
        }
    }

    public static void main(String[] args) {
        int[] arr = {8, 2, 10, 18, 15};
        WilliamMaxheapSort(arr);
        System.out.println("Williams Sorted: " + Arrays.toString(arr)); // [2, 8, 10, 15, 18]
    }
}
