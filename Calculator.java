package Practice;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        float ans = 0;
        System.out.println("Enter an operator: ");
        char op = in.next().trim().charAt(0);
        while (true) {
            if (op == '+' || op == '-' || op == '*' || op == '/') {
                System.out.println("enter two values: ");
                int a = in.nextInt();
                int b = in.nextInt();


                if (op == '+') {
                    ans = a + b;
                }
                if (op == '-') {
                    ans = a - b;
                }
                if (op == '*') {
                    ans = a * b;
                }
                if (op == '/') {
                    if (b == 0) {
                        System.out.println("not valid cannot divide by 0");
                        break;
                    } else {
                        ans = a / b;
                    }

                }

                else if (op == 'x') {
                        System.out.println("operation ends");
                        break;
                    }
                else {
                        System.out.println("invalid operator");
                    }
                System.out.println(ans);
                }


            }

        }
    }


