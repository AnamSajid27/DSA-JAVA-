package Array;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        System.out.println(dup(arr));

    }

    static boolean dup(int[] nums){
        Set<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
            if (set.size() != nums.length) {
                System.out.println(set.size());
                System.out.println(nums.length);
                return true;
            }
//            if(!set.add(x)){
//                return true;
//            }
        }

        return false;
    }
}
