package Array;

public class maxVowels1456 {

    public static void main(String[] args) {
        String s = "leetcode";
        int k = 3;
        System.out.println(maxVowel(s,k));
    }
    static int isVowel(char ch){
        return (ch == 'a' || 'e' == ch || ch == 'i' || ch == 'o' || 'u' == ch) ? 1 : 0;
    }
    static int maxVowel(String s, int k){
        int r=0, window = 0, ans = 0, l = 0;
        char[] c = s.toCharArray();
        for(;r<k;r++){
                window += isVowel(c[r]);
        }
        ans = window;
        while(r<c.length){
                window -= isVowel(c[l++]);
                window += isVowel(c[r++]);
                ans = Math.max(ans,window);
            }

        return ans;
    }





}
