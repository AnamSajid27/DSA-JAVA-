package Practice;

public class LeetCodeQuestion {
    public static void main(String[] args) {
        char[] arr ={'c','f','j'};
        char target = 'g';
        char ans = func(arr,target);
        System.out.println(ans);

    }

    static char func(char[] array, char target){
        int start = 0;
        int end = array.length -1;
        while (start<=end){
            int mid = start + (end-start)/2;
            if(target<array[mid]){
                end= mid-1;
            }
            else {
                start=mid+1;
            }

        }
        return array[start % array.length];
    }




}

