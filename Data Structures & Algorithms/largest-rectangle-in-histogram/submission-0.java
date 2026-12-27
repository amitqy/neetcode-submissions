class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] nsl = findNextSmallestOnLeft(heights);
        int[] nsr = findNextSmallestOnRight(heights);

        int idx = 0, ans = 0;
        for(int e: heights)
        {
            int smallerLeftIndex = nsl[idx]+1;
            int smallerRightIndex = nsr[idx]-1;

            ans = Math.max(ans, ((smallerRightIndex-smallerLeftIndex+1)*e));
            idx++;
        }

        return ans;
    }


    public int[] findNextSmallestOnRight(int[] heights)
    {
        Stack<Integer> s = new Stack<>();
        int n = heights.length;
        int[] nsr = new int[n];
        for(int i = n-1; i >= 0; i--)
        {
            if(s.isEmpty())
            {
                nsr[i] = n;
            }
            else
            {
                while(!s.isEmpty() && heights[i] <= heights[s.peek()])
                {
                    s.pop();
                }
                if(s.isEmpty())
                {
                    nsr[i] = n;
                }
                else
                {
                    nsr[i] = s.peek();
                }
            }
             s.push(i);
        }
        return nsr;
    }


    public int[] findNextSmallestOnLeft(int[] heights)
    {
        Stack<Integer> s = new Stack<>();
        int n = heights.length;
        int[] nsl = new int[n];
        for(int i = 0; i < n; i++)
        {
            if(s.isEmpty())
            {
                nsl[i] = -1;
            }
            else
            {
                while(!s.isEmpty() && heights[i] <= heights[s.peek()])
                {
                    s.pop();
                }
                if(s.isEmpty())
                {
                    nsl[i] = -1;
                }
                else
                {
                    nsl[i] = s.peek();
                }
            }
             s.push(i);
        }
        //System.out.println(Arrays.toString(nsl));
        return nsl;
    }
}
