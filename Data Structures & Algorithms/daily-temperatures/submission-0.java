class Solution {
    public int[] dailyTemperatures(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int n = heights.length;
        int[] nsr = new int[n];
        for(int i = n-1; i >= 0; i--)
        {
            if(s.isEmpty())
            {
                nsr[i] = 0;
            }
            else
            {
                while(!s.isEmpty() && heights[i] >= heights[s.peek()])
                {
                    s.pop();
                }
                if(s.isEmpty())
                {
                    nsr[i] = 0;
                }
                else
                {
                    nsr[i] = s.peek()- i;
                }
            }
             s.push(i);
        }
        return nsr;
    }
}
