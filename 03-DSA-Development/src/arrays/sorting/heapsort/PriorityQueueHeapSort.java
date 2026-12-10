package arrays.sorting.heapsort;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueHeapSort {
    // Ascending order using default Min-Heap PriorityQueue
    public static void sortAscending(int[] arr) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.offer(num);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = minHeap.poll();
        }
    }
    // Descending order using Max-Heap PriorityQueue
    public static void sortDescending(int[] arr) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            maxHeap.offer(num);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = maxHeap.poll();
        }
    }
    public static void main(String[] args) {
        int[] arr = {8, 2, 10, 18, 15};
        sortAscending(arr);
        System.out.println("PQ Ascending: " + Arrays.toString(arr)); // [2, 8, 10, 15, 18]
    }

}
