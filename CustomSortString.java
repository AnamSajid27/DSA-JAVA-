package String;

import java.util.HashSet;
import java.util.Set;

public class CustomSortString {

    public static void main(String[] args) {
        String order = "bcafg";
        String s = "aatfbcda"; //result = bcaftd
        System.out.println(custom(order,s));
    }
    static String custom(String order,String s){
        StringBuilder t = new StringBuilder();
        StringBuilder p = new StringBuilder();
        Set<Character> set = new HashSet<>();
        Set<Character> set1 = new HashSet<>();
        char[] o = order.toCharArray();
        char[] ss = s.toCharArray();
        for (char c :order.toCharArray()){
            set.add(c);
        }
        for(char i =0;i<o.length;i++){
            for (char j =0;j<ss.length;j++) {
                if (o[i] == ss[j]) {
                    t.append(o[i]);
                } else if(!set.contains(ss[j]) ) {
                    p.append(ss[j]);
                    set.add(ss[j]);
                }
            }
        }

        return t.toString() +p;
    }
}
