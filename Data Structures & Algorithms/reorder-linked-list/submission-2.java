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
    public void reorderList(ListNode head) {
        ListNode curr1 = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            curr1 = curr1.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        while(curr1!=null){
            ListNode next = curr1.next;
            curr1.next = prev;
            prev = curr1;
            curr1 = next;
        }
        ListNode list1 = prev;
        ListNode list2 = head;
        // 8->6 list1
        // 2->4 list2
        // 2->8->4
        while(list1.next!=null){
            ListNode temp1 = list1.next;
            ListNode temp2 = list2.next;
            list2.next = list1;
            list1.next = temp2;
            list1 = temp1;
            list2 = temp2;
        }
        
    }
}
