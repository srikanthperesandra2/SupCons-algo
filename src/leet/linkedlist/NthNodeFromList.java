package leet.linkedlist;

/**
 * @author Srikanth L Peresandra
 **/
public class NthNodeFromList {
    static class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode node = head;

            int size=0;

            for(;node!=null;node=node.next) size++;

            if((size-n)==0) {
                head=head.next;
                return head;
            }

            node=head;
            for(int i=1;i<(size-n);i++) {
                node = node.next;
            }

            if(node.next!=null) {
                node.next=node.next.next;
            }else if(node.next==null) {
                head=null;
            }
            return head;
        }
    }
}
