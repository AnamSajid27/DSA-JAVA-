package String;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String  s = "abcabcbb";
        System.out.println(longest(s));
    }
    static int longest(String s){
        int res = 0; int left=0 ,i= 0;
        Map<Character,Integer> map = new HashMap<>();
        for (;i<s.length();i++){
            int idx =map.getOrDefault(s.charAt(i),-1);
            if (idx != -1 && idx >= left) {
                res = Math.max(res, i-1-left +1);
                left = idx +1;
            }
            map.put(s.charAt(i),i);

        }
        return Math.max(res, i-1-left +1);
    }
}
