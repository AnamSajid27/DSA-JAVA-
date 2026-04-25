package Array;

import java.util.HashMap;
import java.util.Map;

public class CountNumberOfNiceSubarrays {
    public static void main(String[] args) {
        int[] arr = {1,1,2,1,1};
        int k = 3;
        count(arr,k);
    }
    static int count(int[] nums, int k){
        int res = 0;
        int curr = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for (int i : nums){
            curr += i % 2;
            res += map.getOrDefault(curr -k,0);
            map.put(curr, map.getOrDefault(curr,0)+1);

        }
        return res;
    }
}
