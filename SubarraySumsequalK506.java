package Array;

public class SubarraySumsequalK506 {
    public static void main(String[] args) {
        int[] arr = {1,0,1,2,1,0,4,1,3};
        int k =4;
        subArray(arr,k);
    }
    static int subArray(int[] nums,int k){
        int res=0, l=0,r=0,temp=0,sum=0;

        for(;l<nums.length;l++){
            if(l != 0){
                 temp += nums[l-1];
            }
            if( temp + nums[l] == k ){
                sum += 1;
            }
            else {

            }
        }








        return res;
    }
}
