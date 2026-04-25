package String;

public class MergeStringsAlter {

    public static void main(String[] args) {
        String str = "an";
        String st  = "pqrs";

        System.out.println(mergeAlter(str,st));
    }
    static String mergeAlter(String a,String b){
        int i = 0, j = 0;
        int k = 0;
        StringBuilder sb = new StringBuilder();
        while(i < a.length() && j < b.length()) {
            if(k%2 == 0) {
                sb.append(a.charAt(i++));
            } else {
                sb.append(b.charAt(j++));
            }
            k++;
        }
        while(i < a.length()) {
            sb.append(a.charAt(i++));
        }
        while(j < b.length()) {
            sb.append(b.charAt(j++));
        }
        return sb.toString();


    }
}
