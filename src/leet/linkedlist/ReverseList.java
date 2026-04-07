package leet.linkedlist;

/**
 * @author Srikanth L Peresandra
 **/
public class ReverseList {

    static class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode node=head,previous=null;
            for(;node!=null;) {
                ListNode nodeNext= node.next;
                node.next=previous;
                previous=node;
                node=nodeNext;
            }
            head=previous;
            return head;
        }
    }
}
