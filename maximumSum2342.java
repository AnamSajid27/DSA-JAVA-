package Array;

import java.util.HashMap;
import java.util.Map;

public class maximumSum2342 {
    public static void main(String[] args) {
        int[] arr = {18,43,36,13,7};
        System.out.println(maxSum(arr));
    }
    static int digitSum(int n){
        int ans = 0;
        while(n>0){
            ans += n % 10;
            n = n /10;
        }
        return ans;
    }
    static int maxSum(int[] nums){
  //      int ans = Integer.MIN_VALUE;
//        for(int i=0;i<nums.length;i++){
//            for (int j = nums.length-1;j>0;j--){
//                    if (digitSum(nums[i]) == digitSum(nums[j]) && i != j){
//                        ans = Math.max(ans,nums[i] +nums[j]);
//                    }
//            }
//        }
        //return ans == Integer.MIN_VALUE ? -1 :ans;


        Map<Integer,Integer> map = new HashMap<>();
        int ans = -1;
        for(int i=0;i<nums.length;i++){
            int s = digitSum(nums[i]);
            if (map.containsKey(s)){
                ans = Math.max(ans, nums[i] + map.get(s));
                if(nums[i] > map.get(s)){
                    map.put(s,nums[i]);
                }
            }else{
                map.put(s,nums[i]);
            }
        }
        return ans;
    }


}
