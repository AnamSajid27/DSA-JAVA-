package Practice;

import java.util.Scanner;

public class FunctionDemo {
    public static void main(String[] args) {
        sum();
    }

    static void sum(){
        Scanner in = new Scanner(System.in);
        System.out.println("enter two number: ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int sum = num1+num2;
        System.out.println("the sum is: " +sum);
    }
}
