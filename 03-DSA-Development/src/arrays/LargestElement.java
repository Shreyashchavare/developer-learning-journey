package arrays;

public class LargestElement {
    public static int largest(int[] arr) {
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > ans) {
                ans = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{5, 3, 8, 9, 1, 7, 6, 4};
        System.out.println("Largest element in array : " + largest(arr));
    }
}
