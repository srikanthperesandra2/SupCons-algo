package leet.linkedlist;

/**
 * @author Srikanth L Peresandra
 **/
public class MergeTwoSortedList {

    class Solution {
        private ListNode mergedListHead=null;
        private ListNode currentNodeInMergedList=null;
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

            if(list1==null && list2!=null) {
                return list2;
            }
            if(list1!=null && list2==null){
                return list1;
            }

            ListNode nodeList1=list1,nodeList2=list2;
            while(nodeList1!=null || nodeList2!=null) {
                if(nodeList1!=null && nodeList2==null) {
                    addNodeToMergedList(nodeList1);
                    nodeList1=nodeList1.next;
                }
                else if(nodeList1==null && nodeList2!=null) {
                    addNodeToMergedList(nodeList2);
                    nodeList2=nodeList2.next;
                }else{
                    if (nodeList1.val==nodeList2.val) {
                        addNodeToMergedList(nodeList1);
                        addNodeToMergedList(nodeList2);
                        nodeList1=nodeList1.next;
                        nodeList2=nodeList2.next;
                    }
                    else if(nodeList1.val<nodeList2.val) {
                        addNodeToMergedList(nodeList1);
                        nodeList1=nodeList1.next;
                    }else{
                        addNodeToMergedList(nodeList2);
                        nodeList2=nodeList2.next;
                    }
                }
            }
            return mergedListHead;
        }
        private void addNodeToMergedList(ListNode nodeToAdd) {
            //Add to merged List
                if(mergedListHead==null){
                    mergedListHead=new ListNode(nodeToAdd.val,null);
                    currentNodeInMergedList=mergedListHead;
                }else{
                    currentNodeInMergedList.next=new ListNode(nodeToAdd.val,null);
                    currentNodeInMergedList=currentNodeInMergedList.next;
                }
        }
    }
}
