/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
        while(lists.length>1){
            List<ListNode> mergedLists = new ArrayList();
            for(int i = 0;i<lists.length;i+=2){
                ListNode list1 = lists[i];
                ListNode list2;
                if((i+1)<lists.length){
                    list2 = lists[i+1];
                }
                else{
                    list2 = null;
                }
                mergedLists.add(mergeTwoLists(list1,list2));
            }
            ListNode[] temp = new ListNode[mergedLists.size()];
            for (int i = 0; i < mergedLists.size(); i++) {
                temp[i] = mergedLists.get(i);
            }
            lists =temp;
        }
        return lists[0];
    }
    public ListNode mergeTwoLists(ListNode l1,ListNode l2){
        ListNode dummy = new ListNode(0);
        ListNode head = dummy;
        while(l1!=null && l2!=null){
            if(l1.val<l2.val){
                dummy.next = l1;
                l1 = l1.next;
            }
            else{
                dummy.next = l2;
                l2 = l2.next;
            }
            dummy = dummy.next;
        }
        if(l1!=null){
            dummy.next = l1;
        }
        if(l2!=null){
            dummy.next = l2;
        }
        return head.next;
    }
}
