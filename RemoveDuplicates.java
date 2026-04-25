package Array;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {0,1,1,2,2,2,2,3,4,4,4,4,5};
        System.out.println(Arrays.toString(remove(arr)));
    }
    static int[] remove(int[] arr){
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int j : arr) set.add(j);
        return set.stream().mapToInt(Integer::intValue).toArray();
    }
}
