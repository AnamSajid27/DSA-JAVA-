package String;

public class ReverseVowels {
    public static void main(String[] args) {
        String st = "hello world";
        System.out.println(rev(st));
    }
    static String rev(String str){
        int j = 0;
        String vowel = "";
        char[] ch = str.toCharArray();
        for (int i = 0; i < ch.length; i++){
            if(isVowel(ch[i])){
                j++;
                vowel += ch[i];

            }
        }
        for (int i = 0; i < ch.length; i++) {
            if (isVowel(ch[i])) {
                ch[i] = vowel.charAt(--j);
            }
        }

        return String.valueOf(ch);



    }
    static boolean isVowel(char c) {
        return (c == 'a' || c == 'A' || c == 'e'
                || c == 'E' || c == 'i' || c == 'I'
                || c == 'o' || c == 'O' || c == 'u'
                || c == 'U');
    }
}
