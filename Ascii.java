package Practice;

public class Ascii {

    public static void main(String[] args) {
         String st = "rtctihjbcnvkl.jlo";

         convert(st);

    }
    static void convert(String s){
        for(int x=0; x<s.length();x++){
            System.out.println(s.charAt(x) - 0);

        }
    }
}
