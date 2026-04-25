package Array;

public class SearchInsertPosition {
    public static void main(String[] args) {
        int[] arr = {1,3,4,5,7};
        int target = 5;
        int ans = search(arr,target);
        System.out.println(ans);
    }
    static int search(int[] arr ,int num) {
        int index = 0;
        int last = arr.length-1;

        while (index <= last) {
            int mid = index + (last - index) / 2;
            if (arr[mid] < num) {
                index = mid + 1;

            } else if (arr[mid] > num) {
                last = mid - 1;

            }else {
                return mid;
            }
        }
        System.out.println("running");
        return index;
    }
}
