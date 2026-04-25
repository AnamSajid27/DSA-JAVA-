package String;


import java.util.HashMap;

public class Isomorphic  { //also word pattern
    public static void main(String[] args) {

        String s = "too";
        String t = "bkj";
        isIso(s,t);
    }
    static boolean isIso(String s,String t){
        HashMap<Character,Character> map = new HashMap<>();
        for (int i =0;i<s.length();i++) {
            char ss = s.charAt(i);
            char tt = t.charAt(i);
            if((map.containsKey(ss) && map.get(ss) != tt) || (!map.containsKey(ss) &&map.values().contains(tt) )){
                return false;
            }
            map.put(ss,tt);
        }
        return true;
    }
}
