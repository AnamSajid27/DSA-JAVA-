package Practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Test {

    public static void main(String[] args) {

        String a = "687";
        String t = "9789";


        System.out.println();


        String str = "anamsajidrahman";
        counter(str);
        char[] ch = str.toCharArray();

        System.out.println(Arrays.toString(ch));
        List<Integer> A = Arrays.asList(1, 2, 34, 53, 14, 53, 1);
        List<Integer> b = A.stream().distinct().collect(Collectors.toList());
        System.out.println(b.toString());
    }

    static  void counter(String s){
        HashMap<Character,Integer> hashMap = new HashMap<>();

        for(int i = 0; i< s.length(); i++){
            if(s.charAt(i) != s.charAt(s.length()-1) && s.charAt(i) == s.charAt(i+1)){
                hashMap.put(s.charAt(i),s.charAt(i) +1);

            }
            hashMap.put(s.charAt(i),0);
        }
        System.out.println(hashMap);
    };


}
