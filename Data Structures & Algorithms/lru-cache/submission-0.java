class LRUCache {

    HashMap<Integer, Node> map;
    int currCapacity = 0, totalCapacity = 0;
    Node head, tail;
    public LRUCache(int capacity) {
        map = new HashMap<>();
        currCapacity = 0;
        totalCapacity = capacity;
        head = new Node(-1, -1, null, null);
        tail = new Node(-1, -1, null, null);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(map.containsKey(key))
        {
            Node node = map.get(key);
            removeFromLocation(node);
            putBeforeTail(node);
            return node.val;
        }
        return -1;
    }

    
    public void put(int key, int value) {
        if(map.containsKey(key))
        {
            Node node = map.get(key);
            node.val = value;
            removeFromLocation(node);
            putBeforeTail(node);
            return;
        }
        else
        {
            Node node = new Node(key, value, null, null);
            if(currCapacity == totalCapacity)
            {
                currCapacity--;
                if(head.next != null)
                {
                    map.remove(head.next.key);
                }
                removeFromLocation(head.next);
                putBeforeTail(node);
            }
            else
            {
                if(currCapacity == 0)
                {
                    node.prev = head;
                    head.next = node;
                }
                putBeforeTail(node);
                
            }
            currCapacity++;
            map.put(key, node);
        }
    }

    public void removeFromLocation(Node location)
    {
        Node next = location.next;
        Node prev = location.prev;

        next.prev = prev;
        prev.next = next;

        location.next = null;
        location.prev = null;
    }

    public void putBeforeTail(Node node)
    {
        Node tailPrev = tail.prev;
        node.next = tail;
        tailPrev.next = node;
        tail.prev = node;
        node.prev = tailPrev;
    }
}



class Node
{
    int val;
    int key;
    Node next;
    Node prev;
    Node(int key,int val, Node next, Node prev)
    {
        this.val = val;
        this.next = next;
        this.prev = prev;
        this.key = key;
    }
}


