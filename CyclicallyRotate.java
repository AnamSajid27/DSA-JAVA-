package Array;

import java.util.Arrays;

public class CyclicallyRotate {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7};
        rotate(arr);
    }
    static void rotate(int[] a){
        int temp = a[a.length-1];
        for(int i=a.length-1; i>0; i--){
            a[i]=a[i-1];
        }
        a[0]= temp;
        System.out.println(Arrays.toString(a));
    }

}
