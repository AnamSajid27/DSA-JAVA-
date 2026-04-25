package Recursion;

import java.util.ArrayList;

public class TargetElement {

    public static void main(String[] args) {
        int[] arr = {1,2,3,5,4,7,89,54};
        int el = 4;
        int index= 0;
        System.out.println(target(arr,el,index));

    }

    static ArrayList<Integer> target(int[] arr, int ele, int index){
        ArrayList<Integer> list = new ArrayList<>();

        if (index == arr.length){
            return list;
        }
        if(arr[index] == ele){
            list.add(index);
        }
        ArrayList<Integer> arrayList = target(arr,ele,index+1);
         list.addAll(arrayList);
         return list;
    }

}
