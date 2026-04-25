package Searching;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {23,43,31,90,45,67,11,72,29};
        int target = 45;
        int ans = linearSearch(arr, target);
        System.out.println(ans);

    }


    static int linearSearch(int[] arr,int target){
        if(arr.length==0){
            return -1;
        }

        for (int index= 0; index<arr.length; index++){
            int element = arr[index];
            if(element== target){
              //  return index;
                return element;

            }
        }
        return -1;
    }



}
