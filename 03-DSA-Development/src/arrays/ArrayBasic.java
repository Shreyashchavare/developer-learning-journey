package arrays;

public class ArrayBasic {
    // sum of element of an array
    public static int sum(int[] arr, int n){
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }
        return sum;
    }

    //count of odd digits in an array
    public static int oddCount(int[] arr, int n){
        int count = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 == 1){
                count++;
            }
        }
        return count;
    }

    public static boolean isSorted(int[] arr, int n){
        for(int i = 0; i < n - 1; i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }

    public static int[] reverseArray(int[] arr, int n){
        for(int i = 0; i < n/2; i++){
            int temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1] = temp;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int n = arr.length;
        //Sum of elements of an array
        System.out.println(sum(arr, n));
        //Count of odd numbers in an array
        System.out.println(oddCount(arr, n));
        // Is array sorted
        System.out.println(isSorted(arr, n));
        // reverse an array
        int[] arr2 = reverseArray(arr, n);
        for(int element: arr2){
            System.out.print(element + " ");
        }

    }

}
