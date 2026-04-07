package leet.linkedlist;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

/**
 * @author Srikanth L Peresandra
 **/
public class ListPalindrome {

public class Solution {
    public boolean hasCycle(ListNode head) {

        Set<ListNode> cycleExists = new HashSet<>();
        for(ListNode node=head;node!=null;node=node.next){
            if(cycleExists.contains(node)) {
                return true;
            }
            cycleExists.add(node);
        }
        return false;
    }

    public boolean hasCycle2(ListNode head) {
        if(head==null) {
            return false;
        }
        ListNode slowPointer=head, fastPointer = head;
        while(true) {
            slowPointer=slowPointer.next;
            if(fastPointer.next!=null) fastPointer=fastPointer.next.next;
            if(slowPointer == null || fastPointer == null) return false;
            if (slowPointer == fastPointer) return true;
        }
    }
}
}
