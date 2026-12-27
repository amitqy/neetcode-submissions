class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Node> nodes = new ArrayList<>();
        for(int i = 0; i < position.length; i++)
        {
            Node node = new Node(position[i], speed[i]);
            nodes.add(node);
        }
        Collections.sort(nodes, (a,b)->{
            return Integer.compare(a.pos, b.pos);
        });

        Stack<Double> s = new Stack<>();
        Collections.reverse(nodes);
        for(Node node: nodes)
        {
            double time = (double)(target - node.pos)/(double)node.speed;
           // System.out.print(time + " ");
            if(s.isEmpty())
            {
                s.push(time);
            }
            else
            {
              if(time > s.peek())
              {
                s.push(time);
              }
            }
        }
        return s.size();
    }
}

class Node{
    int pos;
    int speed;
    double time;
    public Node(int pos, int speed)
    {
        this.pos = pos;
        this.speed = speed;
    }
}
 