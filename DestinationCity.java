package LinkedList;

import java.util.*;

public class DestinationCity {
    public static void main(String[] args) {

        List<List<String>> list = Arrays.asList(
                Arrays.asList("B", "C"),
                Arrays.asList("D", "B"),
                Arrays.asList("C", "A")
        );
        System.out.println(destCity(list));

    }
    static String destCity(List<List<String>> list){
        Set<String> set = new HashSet<>();
        for (List<String> lists:list
             ) {
            set.add(lists.get(0));
            
        }
        for (List<String> path:list
             ) {
            if(!set.contains(path.get(1)))
           return path.get(1);

        }
        return null;
    }
}
