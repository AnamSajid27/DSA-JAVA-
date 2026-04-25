package Array;

public class DifferenceOfSums2894 {
    public static void main(String[] args) {
        int n = 10;
        int m = 3;
        System.out.println(diff(m,n));
    }
    static int diff(int m,int n){
        int res = 0;
        int sum1 =0;
        int sum2 = 0;
        for(int i = 1; i<=n;i++){
            if(i % m ==0){
                sum1 += i;
            } else {
                sum2 += i;
            }
        }

        res = Math.abs(sum1-sum2);

        return res ;

    }
}
