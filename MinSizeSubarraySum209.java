package Array;

public class MinSizeSubarraySum209 {
    public static void main(String[] args) {
        int[] arr = {2,3,1,2,4,3};
        int target = 7; //output 2
        System.out.println(subarray(arr,target));
    }
    static int subarray(int[] nums, int target){
        int res = nums.length+1 ,l=0,r=0,sum=0;
        for (;r<nums.length;r++){
            sum += nums[r];
           while( sum >= target){
               res = Math.min(res,r-l+1);
               sum -= nums[l++];
            }
        }
        return res == nums.length+1 ? 0:res;
    }
}
