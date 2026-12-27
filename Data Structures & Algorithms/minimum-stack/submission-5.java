class MinStack {
    Stack<Node> stk;
    int currMin;
    public MinStack() {
        stk = new Stack<>();
        currMin = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        currMin = Math.min(currMin, val);
        stk.push(new Node(val, currMin));
    }
    
    public void pop() {
        stk.pop();
        // when popped, don't forget to reset the current min
        currMin = stk.isEmpty() ? Integer.MAX_VALUE : stk.peek().min;
    }
    
    public int top() {
        return stk.peek().val;
    }
    
    public int getMin() {
        return currMin;
    }
}

class Node
{
    int val;
    int min;
    Node(int val, int min)
    {
        this.val = val;
        this.min = min;
    }
}
