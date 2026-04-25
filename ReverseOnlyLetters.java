package String;

import java.util.Arrays;
import java.util.HashSet;

public class ReverseOnlyLetters {
    public static void main(String[] args) {
        String s = "Test1ng-Leet=code-Q!";
        System.out.println(reverse(s));
    }
    static String reverse(String s){
        char[] ch = s.toCharArray();
        int i= 0;
        int j = ch.length -1;
        while(i < j) {
            if (isEng(ch[i])){
                while(!isEng(ch[j])){
                    j--;
                }
                char temp =ch[i];
                ch[i] = ch[j];
                ch[j] = temp;
                j--;
            }
            i++;
        }
        return new String(ch);
    }
    public static boolean isEng(char c){
        return (65 <= c && c <= 90 || 97 <= c && c <= 122);
    }
}



