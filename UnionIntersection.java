package Array;

import java.util.LinkedList;

public class UnionIntersection {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};
        int[] arry = {3,4,5,6};

        uniInt(arr,arry);
        intersect(arr,arry);

    }

    static void uniInt(int[] arr1, int[] arr2){

        int i = 0 , j= 0;

        LinkedList<Integer> list = new LinkedList<>();
        while(i< arr1.length || j<arr2.length){
            while(i>0 && i<arr1.length && arr1[i] == arr1[i-1] ){
                i++;
            }
            while(j>0 && j<arr2.length && arr2[j] == arr2[j-1] ){
                j++;
            }

            if (i>=arr1.length){
                list.add(arr2[j]);
                j++;
                continue;
            }
            if (j>=arr2.length){
                list.add(arr1[i]);
                i++;
                continue;
            }
            if(arr1[i]<arr2[j]) {
                list.add(arr1[i]);
                i++;
            } else if (arr2[j]<arr1[i]){
                list.add(arr2[j]);
                j++;
            }
            else {
                list.add(arr1[i]);
                i++;
                j++;
            }
        }
        System.out.println(list);





    }

    static void intersect(int[] a, int[] b){
        int i= 0, j= 0;

        LinkedList<Integer> list2 = new LinkedList<>();
        while(i<a.length && j<b.length){
            while(i>0 && i<a.length && a[i] == a[i-1]  ){
                i++;
            }
            while(j>0 && j<b.length && b[j] == b[j-1]){
                j++;
            }
            if(i>= a.length || j>=b.length){
                break;
            }
            if(a[i] < b[j]){
                i++;
            }
            else if (a[i]>b[j]){
                j++;
            }
            else if(a[i] == b[j]){
                list2.add(a[i]);
                i++;
                j++;
            }


        }
        System.out.println(list2);
    }
}
