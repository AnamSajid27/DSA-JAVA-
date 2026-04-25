package Array;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class UniqueOccurrences {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 1, 1, 3};
        System.out.println(isUnique(arr));
    }

    static boolean isUnique(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            if (map.containsKey(i)) {
                map.put(i, map.getOrDefault(i, 0) + 1);
            } else {
                map.put(i, 1);
            }

        }
        System.out.println(map);
        HashMap<Integer, Integer> newMap = new HashMap<>();

        for (int k : map.values()) {
            if (newMap.containsKey(k)) {
                return false;
            } else
            newMap.put(k, newMap.getOrDefault(k,0)+1);
        }
        return true;
    }

}
