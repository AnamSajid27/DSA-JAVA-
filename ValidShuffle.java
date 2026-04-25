package String;

import java.util.Arrays;

public class ValidShuffle {
    public static void main(String[] args) {
        String s = "anam";
        String o = "khan";
        String p = "anam sajid rahman";
        p.trim();
        System.out.println(p);
        System.out.println(p.contains(o));
        System.out.println(p.indexOf(o));

        if (validShuffle(s,o,p)){
            System.out.println("yes valid");
        }
        else{
            System.out.println("not valid");
        }

    }
    static boolean validShuffle(String a, String b, String c) {
        c = a + b;
        if (a.length() + b.length() != c.length()) {
            return false;
        }

        char[] aa = a.toCharArray();
        char[] bb = b.toCharArray();
        char[] cc = c.toCharArray();
        Arrays.sort(aa);
        Arrays.sort(bb);
        Arrays.sort(cc);
        int i = 0, j = 0, k = 0;
        while (k < cc.length) {
            if (i < aa.length && aa[i] == cc[k]) {
                i++;
            } else if (j < bb.length && bb[j] == cc[k]) {
                j++;
            }

            else {
                k++;
              return false;
            }
        }
        return i>= aa.length && j> bb.length;

    }


}