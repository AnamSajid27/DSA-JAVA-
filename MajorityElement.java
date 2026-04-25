package Array;

import java.util.*;
import java.util.stream.Stream;

public class MajorityElement {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3,1,2,3,1,1, 1, 1, 3, 1};
        System.out.println(majority(arr));
    }
    static int majority(int[] arr){

        Optional<Integer> element ;
        int count = 0;
        int res = 0;

        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i : arr){
            if(map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
                count = Math.max(map.get(arr[i]),map.get(arr[i+1]));

            } else {
                map.put(arr[i],1);
            }
        }
        int maxValueInMap = (Collections.max(map.values()));
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxValueInMap) {
                System.out.println(entry.getKey());
            }
        }

//        int finalCount = count;
//        element= map.entrySet().stream().filter(x -> Objects.equals(x.getValue(), finalCount)).map(Map.Entry ::getKey).findAny();
//        res = element.get();
        return maxValueInMap;
    }
}
