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
        ListNode p1 = head, p2 = head, prev = null;
        /*
            keeping the first half larger leads in case of odd length
            to a much cleaner solution
        */
        while(p2 != null && p2.next != null)
        {
            p1 = p1.next;
            p2 = p2.next.next;
        }

        p2 = reverse(p1.next);
        p1.next = null;
        p1 = head;
    
        while(p1 != null && p2 != null)
        {
            ListNode p1Next = p1.next;
            ListNode p2Next = p2.next;
            
            p1.next = p2;
            p2.next = p1Next;

            p1 = p1Next;
            p2 = p2Next;
        }
    
    }

    public ListNode reverse(ListNode head)
    {
        ListNode temp = head, prev = null, next = null;

        while(temp != null)
        {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        return prev;
    }
}
