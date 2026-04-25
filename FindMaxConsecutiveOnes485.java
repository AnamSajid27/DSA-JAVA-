package Array;

public class FindMaxConsecutiveOnes485 {
    public static void main(String[] args) {

        int[] arr = {1,1,0,1,1,1,};
        System.out.println(max(arr));
    }

    static int max(int[] nums){
//        int ans = -1;
//        int left = 0;
//        int window = 0;
//        for(int right = 0;right<nums.length;right++){
//            window += nums[right];
//            while(right - left +1 != window){
//                window -= nums[left];
//                left++;
//            }
//            ans = Math.max(ans,right - left + 1);
//        }
//
//        return ans;

        if(nums==null) return 0;
        int max=0, curr=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == 0){
                max = Math.max(max, curr);
                curr=0;
            }
            else{
                curr++;
            }
        }
        return Math.max(max, curr);


    }

}
