package String;

public class ReverseString {
    public static void main(String[] args) {
        reverseString();

        //without method
        String val = "Bunny likes Naina";
        String chr ="";
        for(int i =0; i< val.length(); i++){
           char ch = val.charAt(i);
            chr =  (ch+chr);
        }
        System.out.println(chr);
    }


    //using string builder
    static void reverseString(){
        StringBuilder string = new StringBuilder("Naina likes Bunny");
       string.reverse();
        System.out.println(string);
    }
}
