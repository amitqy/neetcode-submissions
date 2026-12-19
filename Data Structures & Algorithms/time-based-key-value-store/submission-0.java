class TimeMap {
    HashMap<String, List<Node>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Node node = new Node(value, timestamp);
        if(!map.containsKey(key))
        {
            map.put(key, new ArrayList<>());
            map.get(key).add(node);
        }
        else
        {
            map.get(key).add(node);
        }
        List<Node> nodes = map.get(key);
        Collections.sort(nodes, (a,b)->{
            return Integer.compare(a.tms, b.tms);
        });
        map.put(key, nodes);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
        {
            return "";
        }
        else
        {
            return find(map.get(key), timestamp);
        }
    }

    public String find(List<Node> arr, int timestamp)
    {
        int n = arr.size(), start = 0, end = n-1;
        String ans = "";

        while(start <= end)
        {
            int mid = (start + end)/2;
            if(arr.get(mid).tms == timestamp)
            {
                return arr.get(mid).str;
            }
            else if(arr.get(mid).tms < timestamp)
            {
                ans = arr.get(mid).str;
                start = mid + 1;
            }
            else
            {
                end = mid-1;
            }
        }
        return ans;
    }


}

class Node{
    String str;
    int tms;
    Node(String str, int tms)
    {
        this.str = str;
        this.tms = tms;
    }
}
