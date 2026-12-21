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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode p1 = l1, p2 = l2;
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        int carry = 0, sum = 0;
        while(p1 != null && p2 != null)
        {
            int v1 = p1.val;
            int v2 = p2.val;
            sum = (v1+v2+carry);
            carry = sum/10;
            tail.next = new ListNode(sum%10);
            tail = tail.next;

            p1 = p1.next;
            p2 = p2.next;
        }
        while(p1 != null)
        {
            int v1 = p1.val;
            sum = (v1+carry);
            carry = sum/10;
            tail.next = new ListNode(sum%10);
            tail = tail.next;
            p1 = p1.next;
        }
        while(p2 != null)
        {
            int v1 = p2.val;
            sum = (v1+carry);
            carry = sum/10;
            tail.next = new ListNode(sum%10);
            tail = tail.next;
            p2 = p2.next;
        }
        if(carry == 1)
        {
            tail.next = new ListNode(1);
            tail = tail.next;
        }
        return dummy.next;
    }
}
