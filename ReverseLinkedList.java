package Practice;

import java.util.LinkedList;
import java.util.stream.Collectors;

public class ReverseLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(11);
        list.add(9);
        list.add(8);
        list.add(7);
        list.add(6);
        list.add(5);
        System.out.println(list);
        LinkedList<Integer> list1 = new LinkedList<>();
       list.descendingIterator().forEachRemaining(list1::add);
        System.out.println(list1);
        }


}
