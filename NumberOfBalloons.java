package String;

import java.util.HashMap;
import java.util.Map;

public class NumberOfBalloons {
    public static void main(String[] args) {
        String s = "nlaebolko";
        System.out.println(balloon(s));
    }
    static int balloon(String text){
        Map<Character,Integer> map = new HashMap<>();
        for(char c : text.toCharArray()) {
            if (c == 'b' || c == 'a' || c == 'l' || c == 'o' || c == 'n')
                map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int x = Math.min(map.getOrDefault('b',0),Math.min( map.getOrDefault('n',0),map.getOrDefault('a',0)));
        int xx = Math.min(map.getOrDefault('l',0),map.getOrDefault('o',0));
        return Math.min(xx/2,x);
    }
}
