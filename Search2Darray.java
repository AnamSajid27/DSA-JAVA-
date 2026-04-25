package Searching;

import java.util.Arrays;

public class Search2Darray {
    public static void main(String[] args) {
        int[][] arr={
            {3,6,8},
            {2,9,23,68,93 },
            {11,87,245,97,45 }
        };
        int target = 68;

        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int[][] arr, int num){
        for(int row=0; row< arr.length;row++){
            for(int col=0; col<arr[row].length; col++){
                if(arr[row][col]==num){
                    //return num;
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }

}
