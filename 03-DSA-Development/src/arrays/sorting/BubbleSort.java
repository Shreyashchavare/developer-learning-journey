package arrays.sorting;

public class BubbleSort {
    //Bubble sort:
    /*
    sort by checking two adjacent element and swaping them till i - 1
     */
    public static int[] bubbleSort(int[] arr) {
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = 0; j < arr.length - i - 1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = new int[]{5, 3, 8, 9, 1, 7, 6, 4};
        int[] result = bubbleSort(arr);
        for(int i = 0; i < result.length; i++){
            System.out.print(result[i] + " ");
        }
    }
}
