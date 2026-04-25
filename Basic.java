package Recursion;

public class Basic {
    public static void main(String[] args) {
        int n = 5;
        call(n);
    }
    static void call(int a){
        if(a==0){
            return ;
        }
        System.out.println(a);
         call(a-1);


    }
}
