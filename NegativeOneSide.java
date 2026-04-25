package Array;

import java.util.Arrays;

public class NegativeOneSide {
    public static void main(String[] args) {
        oneSide();
    }
    static void oneSide(){
        int arr[] = { -12, 11, -13, -5, 6, 7, 5, -3, -6};

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        }


    }

