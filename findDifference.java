package String;

public class findDifference {

    public static void main(String[] args) {
        String s = "abcde";
        String t = "abcd";
        diff(s,t);
    }
    static void diff(String a,String b){
        int c = a.compareTo(b);
        System.out.println(c);

    }

}
