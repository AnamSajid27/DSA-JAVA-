package Array;

import java.util.HashMap;
import java.util.Map;

public class LuckyInteger {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,3,3};
        System.out.println(lucky(arr));
    }
    static int lucky(int[] arr){
        int lucky = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i :arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getKey().equals(entry.getValue())) {
                lucky =  Math.max(lucky,entry.getKey());
            }
        }
        return lucky;
    }
}
