package arrays;

import java.util.Arrays;

public class LeftRotateByK {
    // Method 1: Temp array
    public static void leftRotateByKTemp(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        if(k == 0){
            return;
        }

        int[] temp = new int[n];

        for(int i = 0; i < k; i++){
            temp[i] = arr[i];
        }

        for(int i = k; i < n; i++){
            arr[i - k] = arr[i];
        }

        for(int i = 0; i < k; i++){
            arr[n - k + i] = temp[i];
        }
    }

    //Method 2: Reversal Algorithm
    public static void lefttRotateByKReversal(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        if(k == 0){
            return;
        }

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);

    }

    // Helping method reverse
    private static void reverse(int[] arr, int start, int end){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // Method 3 : Cyclic Method
    public static void leftRotateByKCyclic(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        if(k == 0){return;}

        int count = 0;
        for(int start = 0; count < n; start++){
            int current = start;
            int prev = arr[start];

            do{
                int next = (current - k + n) % n;
                int temp = arr[next];
                arr[next] = prev;
                prev = temp;
                current = next;
                count++;
            }while (start != current);

        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        leftRotateByKTemp(arr, 4);
        System.out.println(Arrays.toString(arr));
        lefttRotateByKReversal(arr, 4);
        System.out.println(Arrays.toString(arr));
        leftRotateByKCyclic(arr, 4);
        System.out.println(Arrays.toString(arr));
    }
}
