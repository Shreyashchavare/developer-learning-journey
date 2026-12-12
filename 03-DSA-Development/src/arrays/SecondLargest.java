package arrays;

public class SecondLargest {
    public static int secondLargest(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            }
        }
        return secondMax;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{5, 3, 8, 9, 1, 7, 6, 4};
        System.out.println("Second largest element in array : " + secondLargest(arr));
    }
}
