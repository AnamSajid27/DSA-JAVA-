package String;

public class StringRotated {
    public static void main(String[] args) {
        String s = "ABCD";
        String x = "CDAB";
        String y = "ACBD";
        rotate(s,x);
        rotate(s,y);
    }
    static void rotate(String s1, String s2){
        if(s1.length() != s2.length()){
            System.out.println("Not a rotation array of each other");
            System.exit(0);
        }
        else{
            String s3 = s1 +s1;
            if (s3.indexOf(s2) != -1) {
                System.out.println("yes Rotation of each other");

            }
            else {
                System.out.println("Not a rotation array of each other");
            }


        }
    }
}
