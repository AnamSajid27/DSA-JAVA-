package String;

import java.util.HashMap;
import java.util.Set;
import java.util.stream.Collectors;

public class JewelsAndStones {
    public static void main(String[] args) {
        String jewels = "abAB";
        String stones = "aAbBcC";
        System.out.println(result(jewels,stones));
    }
    static int result(String j, String s){
        int stonesFound = 0;
        Set<Character> set = j.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
        for(char ch : s.toCharArray())
            if(set.contains(ch))
                stonesFound+=1;
        return stonesFound;
    }
}
