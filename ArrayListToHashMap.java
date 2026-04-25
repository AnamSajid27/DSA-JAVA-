package Array;

import java.util.*;

public class ArrayListToHashMap {

    public static void main(String[] args) {
        List<ListItems> list = new ArrayList<ListItems>();
        list.add(new ListItems(1, "Hi"));
        list.add(new ListItems(2, "My"));
        list.add(new ListItems(3, "Name"));
        list.add(new ListItems(4, "Is"));
        list.add(new ListItems(5, "Anam"));

        LinkedList<String> list1 = new LinkedList<>(Arrays.asList("anam","sajid","rahman"));
        list1.removeLast();


        Map<Integer, String> map = new HashMap<>();
        list.forEach(
                (n) -> { map.put(n.getkey(), n.getvalue()); });

        System.out.println("Map : " + map);

        Set<Integer> set = map.keySet();
        for(int i :set){
            System.out.println(i);
        }
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for(Map.Entry<Integer, String> i :entries){
            
        }
    }
}
class ListItems{
    private Integer key;
    private String value;

    public  ListItems(Integer id,String name){
        this.key= id;
        this.value=name;
    }
public Integer getkey() {return key;}

    public String getvalue(){return value;}

}