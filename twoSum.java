package Array;

import java.util.Arrays;

public class twoSum {
    public static void main(String[] args){

        int[] arr = {2,7,11,15,8,6};
        int target = 9;
        System.out.println(Arrays.toString(twoSum(arr,target)));

    }
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
}