package String;

public class IsSubsequence {

    public static void main(String[] args) {
        String s = "ajdsiuejiekas";
        String  t = " asika";
        System.out.println(subsequence(s,t));
    }
    static boolean subsequence(String s, String t){
        if (s.isEmpty())
            return true;
        int i = 0;
        for (final char c : t.toCharArray())
            if (s.charAt(i) == c && ++i == s.length())
                return true;

        return false;
    }
}
