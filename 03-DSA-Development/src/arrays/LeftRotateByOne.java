package arrays;

import java.util.Arrays;

public class LeftRotateByOne {
    public static void  leftRotateByOne(int[] arr) {
        int n = arr.length;
        if(n<= 1) return;

        int first = arr[0];
        for (int i = 1; i < n; i++) {
            arr[i - 1] = arr[i ];
        }
        arr[n - 1] = first;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{5, 3, 8, 9, 1, 7, 6, 4};
        leftRotateByOne(arr);
        System.out.println(Arrays.toString(arr));
    }
}
