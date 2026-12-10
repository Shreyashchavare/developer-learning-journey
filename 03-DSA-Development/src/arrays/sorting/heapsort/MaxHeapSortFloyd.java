package arrays.sorting.heapsort;

import java.util.Arrays;

public class MaxHeapSortFloyd {
    // Max - Heap Sort(parent > child) : Bottom up: Ascending : Floyd's
    public static void floydMaxHeapSort(int[] arr){
        int n = arr.length;
        // 1. Build max-Heap using Floyd's Bottom-up method O(n)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyMax(arr, n, i);
        }

        // 2. Extract element one by one from the heap O(n log n)
        for (int i = n - 1; i > 0; i--) {
            // Move current largest (root) to the end
            swap(arr, 0, i);
            // Fix the reduced Max-Heap
            heapifyMax(arr, i, 0);
        }
    }

    // Supporting method for heap max (heapify)
    private static void heapifyMax(int[] arr, int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        if (l < n && arr[l] > arr[largest]) {
            largest = l;
        }
        if (r < n && arr[r] > arr[largest]) {
            largest = r;
        }
        if (largest != i) {
            swap(arr, i, largest);
            heapifyMax(arr, n, largest);
        }
    }

    // Swap method
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {8, 2, 10, 18, 15};
        floydMaxHeapSort(arr);
        System.out.println("Ascending: " + Arrays.toString(arr)); // [2, 8, 10, 15, 18]
    }
}
