package Array;

import java.util.Arrays;

public class SwapArrayElement {

    public static void main(String[] args) {

        int[] arr = { 1,4,5,7,83,6,23,67,2334,87};


        swap(arr,3,7);



    }

     static int[] swap(int[] arr, int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
        // System.out.println(Arrays.toString(arr));
         return arr;
    }
}
