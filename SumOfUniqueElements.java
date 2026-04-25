package LinkedList;

import java.util.HashSet;
import java.util.Set;

public class SumOfUniqueElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2};
        System.out.println(sum(arr));
    }
    static int sum(int[] nums){
        int sum=0;
        Set<Integer> set = new HashSet<>();
//        Set<Integer> newset = new HashSet<>();
        for (int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
            }
            else if(set.contains(nums[i]))  {
//                newset.add(nums[i]);
                set.remove(nums[i]);
            }
        }
        for (int i : set){
            sum +=i;
        }
        return sum;
    }
}
