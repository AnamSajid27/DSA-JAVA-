package Array;

import java.util.Arrays;

public class ProductExceptSelf {
    public static void main(String[] args) {
        int[] arr = {-1,1,0,-3,3};
        System.out.println(Arrays.toString(product(arr)));
    }
    static int[] product(int[] nums){
//        int prod = 1;
//        for(int i=0;i<nums.length;i++){
//            prod *= nums[i];
//            System.out.println(prod);
//        }
//        for (int j = 0; j<nums.length;j++) {
//            if (nums[j] != 0) {
//                nums[j] = prod / nums[j];
//            }
//            else nums[j] =
//        }
//        return nums;


        final int n = nums.length;
        int[] ans = new int[n];
        ans[0] = 1;
        for (int i = 1; i < n; ++i)
            ans[i] = ans[i - 1] * nums[i - 1];

        int suffix = 1;
        for (int i = n - 1; i >= 0; --i) {
            ans[i] *= suffix;
            suffix *= nums[i];
        }

        return ans;
    }
}
