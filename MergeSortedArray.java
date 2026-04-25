package Array;

import java.util.Arrays;

public class MergeSortedArray {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int m = 4;
        int n = 4;
        int[] arr1 = {2,3,5,6};
        res(arr,arr1,m,n);
        System.out.println(Arrays.toString(res(arr,arr1,m,n)));

    }

    static int[] res(int[] arr, int[] arr1, int m, int n){
        int i,k =0;
        int j = 0;
        int[] merged = new int[arr.length +arr1.length];
        for( i = 0; i< arr.length;i++){
            for ( j = 0; j<arr1.length;j++) {
                if (arr[i] < arr[j]) {
                    merged[k] = arr[i];
                    i++;
                } else {
                    merged[k] = arr1[j];
                    j++;
                }
                k++;
            }
        }
        while(i<arr.length){
            merged[k] = arr[i];
            i++;
            k++;
        }
        while(j <arr1.length){
            merged[k] = arr1[j];
            j++;
            k++;
        }
        return merged;
    }
}
