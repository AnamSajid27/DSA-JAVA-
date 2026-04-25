package String;

import java.util.HashMap;

public class AreOccurrencesEqual {
    public static void main(String[] args) {
        String s = "abcabcccba";
        System.out.println(isEqual(s));
    }
    static boolean isEqual(String st){
        HashMap<Character,Integer> map = new HashMap<>();
        char[] c = st.toCharArray();
        for (int i=0; i<c.length;i++){
            if(map.containsKey(c[i])){
                map.put(c[i],map.get(c[i]) +1);
            }
            else {
                map.put(c[i],1);
            }
        }
        int firstFreq = map.values().iterator().next();
        for (int freq : map.values()) {
            if (freq != firstFreq) {
                return false;
            }
        }
        return true;
    }
}
