package leet.linkedlist;

/**
 * @author Srikanth L Peresandra
 **/
public class DeleteNode {

    static class Solution {
    public void deleteNode(ListNode node) {
        if(node.next!=null) {
            node.val = node.next.val;
            node.next = node.next.next;
        }
    }
  }
}
