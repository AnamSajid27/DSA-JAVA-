package String;

public class RansomNote {
    public static void main(String[] args) {
        String rn =  "aa";
        String mg = "aab";
        System.out.println(Ransom(rn,mg));
    }
    static boolean Ransom(String ransomNote, String magazine) {
        int[] letterCounts = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            letterCounts[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            if (--letterCounts[ransomNote.charAt(i) - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }
}
