package Array;

import java.util.Arrays;

public class KRadiusSubarrayAverages {
    public static void main(String[] args) {
        int[] arr = {7,4,3,9,1,8,5,2,6};
        int k =2;
        System.out.println(Arrays.toString(kRadiusSubarrayAverages(arr, k)));
    }
    static int[] kRadiusSubarrayAverages(int[] nums,int k){
        int n = nums.length;
        int res[] = new int[n];
        Arrays.fill(res,-1);
        int left,sum = 0;
        int kk = k;
        int idx = 2*k + 1;
        if(idx>n){
            return res;
        }
        for(int i = 0; i<idx;i++){
            sum += nums[i];
        }
        res[kk] = (int) (sum / idx);
        for(int i = idx;i<n;i++){
            sum = sum -  nums[i - idx] + nums[i];
            res[++k] = (int) (sum/idx);
        }
        return res;
    }
}
