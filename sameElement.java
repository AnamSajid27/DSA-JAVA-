package Array;

import java.util.Arrays;

public class sameElement {
    public static void main(String[] args) {
        int[] arr = {1,3,4,5,6};
        int[] arr1 = {7,8,5,9,0};
        same(arr,arr1);
        System.out.println((same(arr,arr1)));
    }
    static int same(int[] arr, int[] arr1){
        Arrays.sort(arr);
        Arrays.sort(arr1);
        for (int i=0; i< arr.length;i++){
            for (int j = 0; j<arr1.length;j++){
                if (arr[i] == arr[j]){
                    return i;
                }
            }
        }
        return -1;
    }
}
