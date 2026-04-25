package Practice;

import Searching.BinarySearch;

public class Inheritance extends BinarySearch{

    public static void main(String[] args) {

        BinarySearch b = new BinarySearch();
        int i = 45;
        int arr3[] = {1, 2, 34, 45};
        int a = b.binarySearch(arr3, i);

        System.out.println(a);
    }


}
