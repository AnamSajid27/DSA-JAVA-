package String;

import java.util.Arrays;

public class ValidAnagram {
    public static void main(String[] args) {
        String s = "lamp";
        String t = "palm";
        isAnagram(s,t);
    }
    static boolean isAnagram(String s, String t){
        if (s.length() != t.length()) return false;
        int [] ans = new int[26];
        for(int i = 0; i<s.length();i++){
            ans[s.charAt(i) - 'a']++;
        }
        for(int j=0;j<t.length();j++){
            ans[t.charAt(j) - 'a']--;
            if(ans[t.charAt(j)] - 'a' <= 0){
                return false;
            }
        }
        return true;
//        char[] sc = s.toCharArray();
//        char[] tc = t.toCharArray();
//        Arrays.sort(sc);
//        Arrays.sort(tc);
//        if(new String(sc).equals(new String(tc)))
//            return true;
//        return false;
    }
}
