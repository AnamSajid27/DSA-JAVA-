package Array;

import java.util.Arrays;

public class SquaresSortedArray {
    public static void main(String[] args) {
        int[] arr = {-4,-1,0,3,10};
        System.out.println(Arrays.toString(square(arr)));
    }
    static int[] square(int[] nums){
        //int[] arr = Arrays.stream(nums).map(x -> x *x).toArray();
        int i = 0;
        int j= nums.length-1;
        int [] res = new int[nums.length];
        for (int k = res.length - 1 ; k>= 0 ; k--){
            if (Math.abs(nums[i]) > Math.abs(nums[j])){
                res[k] = nums[i]* nums[i];
                i++;
            } else {
                res[k] = nums[j] *nums[j];
                j--;
            }
        }
        return res;
    }
}
