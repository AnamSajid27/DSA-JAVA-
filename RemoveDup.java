package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDup {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,3,2,3,3,4,5,6};
        System.out.println(remove(arr));
    }

    static List<Integer> remove(int[] arr){
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i<arr.length;i++){
            for (int j= arr.length-1; j>0;j--){
                if(arr[i] != arr[j]){
                 list.add(i);
                }
            }
        }
        return list;

    }
}
