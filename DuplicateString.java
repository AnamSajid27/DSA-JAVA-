package String;

import java.util.*;

public class DuplicateString {

    public static void main(String[] args) {
         String str = "parallel";
         dupUsingSet(str);

    }
    static void duplicate(String st){
        char[] charArr = st.toCharArray();
        Arrays.sort(charArr);
        List<Character> list = new ArrayList<>();

        int i= 0;
        if(charArr[0]== charArr[1]){
            list.add(charArr[0]);
            }
        for(i = 1; i<charArr.length;i++){
            if (charArr[i]== charArr[i-1]){
                list.add(charArr[i]);
                i++;
            }

        }
        System.out.println(list);
    }

    static void dupUsingSet(String st){
        Set<Character> set = new HashSet<>();
        for(int i=0; i<st.length();i++){
            if(!set.add(st.charAt(i))){
                System.out.println(st.charAt(i));
            }
        }
    }

}
