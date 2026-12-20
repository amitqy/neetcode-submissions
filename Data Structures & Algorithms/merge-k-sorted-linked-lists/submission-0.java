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
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(a.val, b.val);
        });
        for(ListNode list: lists)
        {
            if(list != null)
                pq.add(new Node(list, list.val));
        }
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while(!pq.isEmpty())
        {
            Node polled = pq.poll();
            ListNode top = polled.list;
            temp.next = top;
            ListNode next = top.next;
            temp = top;
            top.next = null;
            if(next != null)
                pq.add(new Node(next, next.val));
        }
        return dummy.next;
    }
}

class Node
{
    ListNode list;
    int val;
    Node(ListNode list, int val)
    {
        this.list = list;
        this.val = val;
    }
}
