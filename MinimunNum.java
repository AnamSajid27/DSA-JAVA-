package Practice;

public class MinimunNum {
    public static void main(String[] args) {
        int[] arr = {12,87,34,22,90,11,34,5};
        int value= minNum(arr);
        System.out.println(value);
    }

    static int minNum(int[] arr){

        int ans= arr[0];
        for(int index= 1; index<arr.length;index++){
            if(arr[index]<ans) {
                ans = arr[index];

            }
        }
        return ans;

    }
}
