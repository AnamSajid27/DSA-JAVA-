package Sort;

import java.util.Arrays;

public class AssignCookies {
    public static void main(String[] args) {
        int[] childrenGreed = {1,2,3};
        int[] cookiesAvailable = {1,2};
        contentChildren(childrenGreed,cookiesAvailable);
    }
    static int contentChildren(int[] g , int[] c){
        Arrays.sort(g);
        Arrays.sort(c);
        int i = 0;
        for(int cookie : c){
            if(i<g.length && g[i] <= cookie){
                ++i;
            }
        }
        System.out.println(i);
        return i;
    }
}
