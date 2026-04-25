package Practice;

import java.util.Arrays;

public class PassingArrays {
    public static void main(String[] args) {
        String[] arr = {"a","b","c"};
        System.out.println(Arrays.toString(arr));
        change(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void change(String[] arr){
        arr[1]= "r";
    }
}
