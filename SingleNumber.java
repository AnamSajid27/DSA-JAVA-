package Array;
import java.util.HashMap;

public class SingleNumber {
    public static void main(String[] args) {
        int[] arr = {1,1,4,2,3,3,2};
        single(arr);
    }
    static void single(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        int target = 0;
        for(int i:arr){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i])+1);
            } else {
                map.put(arr[i],1);
            }
        }

        System.out.println(map);
    }
}
