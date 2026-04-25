package Array;

import java.util.Arrays;
import java.util.List;

public class CountPairs2824 {
    public static void main(String[] args) {
       List<Integer> arr = Arrays.asList(-6,2,5,-2,-7,-1,3);
        int target = -2;
        System.out.println(countPairs(arr,target));
    }

    static int countPairs(List<Integer> nums, int target){

//        int res = 0;
//        for(int i = 0;i<nums.length;i++){
//            for (int j =i+1;j<nums.length;j++){
//                int num = nums[i] + nums[j];
//                if( num < target){
//                    res++;
//                }
//            }
//        }
//        return res;
        int res=0;
        nums.sort((a,b) -> a-b);
        int l = 0;
        int r = nums.size()-1;
        while(l != r){
            if (nums.get(l) +nums.get(r) < target ){
                res += r - l;
                l++;
            }else {
                r--;
            }

        }
        return res;
    }
}
