package Array;

import java.util.Arrays;

public class KSmallestElement {

    public static void main(String args[]){
        sort();
    }

    static void sort(){

        int arr[] = {3,6,21,65,87,23,9,4,1,98,5,};
        int k = 4; //find 4th smallest element in array
        for(int i=0; i<arr.length-1; i++){
            for(int j= 0; j<arr.length-1; j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
            System.out.println(Arrays.toString(arr));
            System.out.println(arr[3]);

    }

}

