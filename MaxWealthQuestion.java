package Practice;

public class MaxWealthQuestion {
    public static void main(String[] args) {

        int[][] arr = {
                {2,3,4},
                {6,7,1},
                {4,9,9}
        };

     // wealth(arr);
        System.out.println(wealth(arr));

    }
    public static int wealth(int[][] arr1) {
        int max_wealth = 0;


        for (int person = 0; person < arr1.length; person++) {
            int element = 0;
            for (int bank = 0; bank < arr1[person].length; bank++) {

                element += arr1[person][bank];

            }
            if (element > max_wealth) {
                max_wealth = element;
               // System.out.println("maximum wealth is :" + max_wealth);
            }
        }

       return max_wealth;
    };

    };
