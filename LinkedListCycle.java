package LinkedList;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListCycle {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        int head = 0;
      //  cycle(ListNode);
    }
    static boolean cycle (ListNode head){
        ListNode slow =head,fast = head;
        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow= slow.next;
            if(fast != null && fast.equals(slow)){
                return true;
            }
        }
        return false;
    }

    class ListNode {
     int val;
     ListNode next;
      ListNode(int x) {
         val = x;
         next = null;
     }
    }

}
