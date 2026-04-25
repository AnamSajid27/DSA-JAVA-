package Array;

import java.util.Arrays;

public class sort012 {
    public static void main(String[] args) {
        sortArr012();
    }

    static void sortArr012() {

        int arr[] = {0, 1, 0, 2, 2, 0, 1, 0};
        int a = 0, b = 0, c = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == 0) {
                a += 1;
                //System.out.println(a);
            }
            if (arr[i] == 1) {
                b += 1;
                //System.out.println(b);
            }
            if (arr[i] == 2) {
                c += 1;
                // System.out.println(c);
            }
        }
        int val = 0;
        for (int i = 0; i < a; i++) {
            arr[val++] = 0;
        }
        for (int i = 0; i < b; i++) {
            arr[val++] = 1;
        }
        for (int i = 0; i < c; i++) {
            arr[val++] = 2;
        }
        System.out.println(Arrays.toString(arr));
    }

    }

