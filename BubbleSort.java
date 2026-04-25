package Sort;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {4,2,8,1,9,5,0,3};

        bubbleSort(arr);
        System.out.println(arr.length);


    }
    static void bubbleSort(int[] ar){
        boolean swap;
        for (int i= 0; i < ar.length-1;i++){
            swap=false;
            for (int j = 1; j < ar.length-i; j++){
                if(ar[j] < ar[j-1]){
                    int temp = ar[j];
                    ar[j] = ar[j-1];
                    ar[j-1]= temp;
                    swap=true;
                }
            }
            if(!swap){
                break;
            }

        }
        System.out.println(Arrays.toString(ar));

    }
}
