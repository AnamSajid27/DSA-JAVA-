package Searching;

public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {2,5,8,9,13,56,67,89,100,344,788,};
        int target = 100;
        int ans= binarySearch(arr,target);
        System.out.println(ans);

    }

    protected static int binarySearch(int[] arrN, int element){
        int start =0;
        int end = arrN.length - 1;

        while (start<=end){
            int mid = start + (end-start)/2;
            if(element<arrN[mid]){
                end=mid-1;

            }
            else if(element>arrN[mid]){
                start= mid+1;
            }
            else {
                return mid;
            }

        }
        return -1;
    }
}
