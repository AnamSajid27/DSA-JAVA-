package String;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class FirstLetterToAppearTwice2351 {
    public static void main(String[] args) {
        String s = "abccbaaad";
        System.out.println((appear(s)));
    }
    static char appear(String s){
        HashSet<Character> set = new HashSet<>();
        for ( char c =0;c<s.length();c++){
            if (set.contains(s.charAt(c))){
                return s.charAt(c);
            }
            set.add(s.charAt(c));
        }
        return 0;
    }
}
