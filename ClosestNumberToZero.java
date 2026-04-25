package Array;

public class ClosestNumberToZero {

    public static void main(String[] args) {
        int[] arr = {-4,-2,1,4,8};
        System.out.println( closest(arr));
    }
    static int closest(int[] arr){
        int ans = 0;
        int target = Integer.MAX_VALUE;
        for (int i= 0; i<arr.length;i++){
            int val = Math.abs(arr[i]);
            if(val < target){
                target = val;
                ans = arr[i];
            }
            else if(val == target && arr[i] > ans){
                ans = arr[i];
            }
        }
        return ans;
    }
}
