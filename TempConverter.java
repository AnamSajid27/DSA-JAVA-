package Practice;

import java.util.Scanner;

public class TempConverter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter temperature in celcius: ");
        float tempC = input.nextFloat();

        float tempF = (tempC* 9/5) +32;


        System.out.println("Temperature in Farenheit Is: " +tempF);

    }
}
