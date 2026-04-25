package Array;

import java.util.Arrays;

public class CyclicallyRotateK {
    public static void main(String[] args) {

        int[] num = {1,2,3,4,5,6,7};
        rotate(num ,3);
    }
    static void rotate(int[] nums, int k){

        int[] arr= new int[nums.length];
        for (int i =0;i<nums.length;i++){
                arr[(i+k) % nums.length] = nums[i];
            }
        nums= arr;

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(nums));
    }

}
