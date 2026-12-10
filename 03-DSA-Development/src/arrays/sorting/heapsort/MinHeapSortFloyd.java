package arrays.sorting.heapsort;

import java.util.Arrays;

public class MinHeapSortFloyd {
    // Min - Heap Sort(parent < child) : Bottom up: Descending : Floyd's
    public static void floydMinHeapSort(int[] arr) {
        int n = arr.length;
        //Build Min - Heap using Floyd's Bottom up method
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyMin(arr, n, i);
        }
        // Extract smallest element one by one to end
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapifyMin(arr, i, 0);
        }
    }

    // Swap method
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    // Min Heap (Heapify Method)
    private static void heapifyMin(int[] arr, int n, int i) {
        int smallest = i;
        int left =  2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }
        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }
        if (smallest != i) {
            swap(arr, i, smallest);
            heapifyMin(arr, n, smallest);
        }
    }

    public static void main(String[] args) {
        int[] arr = {8, 2, 10, 18, 15};
        floydMinHeapSort(arr);
        System.out.println("Descending: " + Arrays.toString(arr)); // [18, 15, 10, 8, 2]
    }
}
