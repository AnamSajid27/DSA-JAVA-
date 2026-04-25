package Array;

public class RepeatElement {
    public static void main(String[] args) {

        int arr[] = {1, 2, 6, 3, 68, 4, 2, 7, 4, 66, 8, 3, 9};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[j]);
                }

            }
        }


    }
}
