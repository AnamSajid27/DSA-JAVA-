package Array;

import java.util.HashMap;
import java.util.Map;

public class MinimumConsecutiveCardPickUp2260 {

    public static void main(String[] args) {
        int[] arr = {3,4,2,3,4,8};
        System.out.println(card(arr));
    }

    static int card(int[] nums){
        int ans = Integer.MAX_VALUE;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                ans = Math.max(ans,i - map.get(nums[i]) +1);
            }
            map.put(nums[i],i);
        }
        return ans == Integer.MAX_VALUE ? -1:ans;

    }
}
