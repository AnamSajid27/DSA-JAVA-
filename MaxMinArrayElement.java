package Array;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MaxMinArrayElement {
    public static void main(String[] args) {

        int arr[] = {34,56,234,675,86,12,6,786,32};
       // Arrays.sort(arr); //you can also use Math.min and Math.max
      //  System.out.println("Maximum number is: " + arr[arr.length-1] +  " and Minimum number is: " + arr[0]);

        System.out.println(max(arr));


    }

    static int max(int[] arr){
        int temp = arr[0];
        for(int i =0; i< arr.length; i++){
            if(arr[i] > arr[0]){
                 temp = arr[i];
            }
        }
        return temp;
    }
}
