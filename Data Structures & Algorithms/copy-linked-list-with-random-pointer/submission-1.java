/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        /**
        map random pointer of orignal list, and copy of its pointed node
        */
        HashMap<Node, Node> randomAndNew = new HashMap<>();
        /**
        map random pointer of origninal list node, and its newly created copy
        */
        HashMap<Node, Node> currAndNew = new HashMap<>();

        Node temp = head;
        if (temp == null)
            return null;

        while (temp != null) {
            Node random = temp.random;
            if (random != null) {
                if (!randomAndNew.containsKey(random)) {
                    if (!currAndNew.containsKey(random)) {
                        Node newNode = new Node(random.val);
                        currAndNew.put(random, newNode);
                        randomAndNew.put(random, newNode);
                    } else {
                        randomAndNew.put(random,currAndNew.get(temp));
                    }
                }
            } else {
                randomAndNew.put(random, null);
            }
            temp = temp.next;
        }

        temp = head;
        Node dummy = new Node(-100);
        Node tail = dummy;
        while (temp != null) {
            Node newNode = null;
            int val = temp.val;
            if (!currAndNew.containsKey(temp)) {
                newNode = new Node(val);
            } else {
                newNode = currAndNew.get(temp);
            }
            tail.next = newNode;
            tail = newNode;
            Node random = temp.random;
            if (randomAndNew.containsKey(random)) {
                newNode.random = randomAndNew.get(random);
            }

            temp = temp.next;
        }
        return dummy.next;
    }
}
