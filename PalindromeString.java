package String;

import org.jetbrains.annotations.NotNull;

public class PalindromeString {

    public static void main(String[] args) {

        String str = "A man, a plan, a canal panama";
        String st = "Madam";

        if (palindrome(str)) {
            System.out.println(str +" is palindrome");
        } else {
            System.out.println(str +" not palindrome");
        }

    }
        static boolean palindrome(@NotNull String string) {
            int n = string.length() ;
            for (int i = 0; i < n / 2; i++) {
                if (string.charAt(i) != string.charAt(n - 1 - i)) {
                    return false;
                }
            }
            return true;

        }



}
