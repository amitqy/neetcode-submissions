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
        HashMap<Node, Node> randomAndNew = new HashMap<>();
        HashMap<Node, Node> intAndNew = new HashMap<>();

        Node temp = head;
        if (temp == null)
            return null;

        while (temp != null) {
            Node random = temp.random;
            if (random != null) {
                if (!randomAndNew.containsKey(random)) {
                    if (!intAndNew.containsKey(random)) {
                        Node newNode = new Node(random.val);
                        intAndNew.put(random, newNode);
                        randomAndNew.put(random, newNode);
                    } else {
                        randomAndNew.put(random,intAndNew.get(temp));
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
            if (!intAndNew.containsKey(temp)) {
                newNode = new Node(val);
            } else {
                newNode = intAndNew.get(temp);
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
