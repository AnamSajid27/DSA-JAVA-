package Array;

import java.util.HashSet;

public class Single {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,3,2,1};
        System.out.println(single(arr));

    }
    static int single(int[] arr){

        HashSet<Integer> set = new HashSet<>();
        int b = 0 ;
        for(int i : arr){
            set.add(i);
            if(set.contains(arr[i])){
                System.out.println("finding");
            } else {
                b = arr[i];
            }
        }
        return b;
    }
}
