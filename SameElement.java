package Practice;

import java.util.ArrayList;
import java.util.List;

public class SameElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        int[] arr1 = {2,3,4,5,6,7,8};
        same(arr,arr1);
    }

    static void same(int[] a, int[] b){
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i<a.length;i++){
            for (int j = 0; j<b.length; j++){
                if(a[i]==b[j]){
                    list.add(a[i]);
                    //System.out.println(a[i]);

                }
            }
        }
        System.out.println(list);
    }

}
