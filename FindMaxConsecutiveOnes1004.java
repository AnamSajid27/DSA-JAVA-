package Array;

public class FindMaxConsecutiveOnes1004 {
    public static void main(String[] args) {
        int[] arr = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 2;
        System.out.println(max(arr,k));
    }
    static int max(int[] nums, int k){
        int ans=0;
        int left = 0;
        int sum = 0;
        for (int right =0;right<nums.length;right++){
            sum += nums[right];
            while (sum + k < right-left +1){
                sum -= nums[left];
                left++;
            }
            ans = Math.max(ans,right - left +1);
        }

        return ans;
    }
}
