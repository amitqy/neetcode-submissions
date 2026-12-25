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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        ListNode p1 = dummy, p2 = dummy;
        dummy.next = head;
        if(head == null)
            return null;
        
        int k = n;

        while(k != 0)
        {
            p2 = p2.next;
            k--;
        }
        while(p2 != null && p2.next != null)
        {
            p1 = p1.next;
            p2 = p2.next;
        }
        if(p1.next != null)
            p1.next = p1.next.next;
        return dummy.next;
    }
}
