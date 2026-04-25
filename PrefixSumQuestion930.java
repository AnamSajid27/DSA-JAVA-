package Array;

import java.util.HashMap;

public class PrefixSumQuestion930 {
    public static void main(String[] args) {
        int[] arr = {1,0,1,0,2};
        sum(arr,3);
    }
    static int sum(int[] nums,int k){
        int res =0,ps=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,0);
        for (int i = 0;i<nums.length;i++){
            ps += nums[i];
            res += map.getOrDefault(ps - k,0);
            map.put(ps,map.getOrDefault(ps,0)+1);
        }
        return res;
    }
}
