package Array;

import Practice.Main;

import java.util.HashSet;
import java.util.Set;

public class CheckIfPangram1832 {
    public static void main(String[] args) {
        String s = "jhguy";
        System.out.println(isPangram(s));
    }
     static boolean isPangram(String s){
        Set<Character> set = new HashSet<>();
        for ( int c=0;c<s.length();c++){
            set.add(s.charAt(c));
        }
         if( set.size() == 26)return true;
        return false;
     }

}
