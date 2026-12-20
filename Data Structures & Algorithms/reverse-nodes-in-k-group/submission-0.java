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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head, prevNode = null, nextNode = null;
        while(temp != null)
        {
            ListNode kThNode = getKthNode(temp,k);
           
            if(kThNode == null)
            {
                if(prevNode != null)
                    prevNode.next = temp;
                break;
            }
          //   System.out.println(kThNode.val);
            nextNode = kThNode.next;
            kThNode.next = null;
            reverseList(temp);
            if(head == temp)
            {
                head = kThNode;
            }
            else
            {
                prevNode.next = kThNode;
            }
            prevNode= temp;
            temp = nextNode;
        }
 
        //head = getKthNode(head, k);
        return head;
    }

    public ListNode getKthNode(ListNode temp, int k)
    {
        // 1 2 3
        k = k-1;
        while(temp != null && k > 0 )
        {
            temp = temp.next;
            k--;
        }
        if( k == 0)
        return temp;
        return null;
    }
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, curr= head, next = null;
        while(curr != null)
        {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
