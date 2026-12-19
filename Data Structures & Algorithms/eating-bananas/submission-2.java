class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int start = 1, end = 0, ans = Integer.MAX_VALUE;
        for(int e: piles)
        {
            end = Math.max(e, end);
        }
        while(start <= end)
        {
            int mid = (start+ end)/2;
            if(canEat(piles, h, mid))
            {
                ans = Math.min(ans, mid);
                end = mid-1;
            }
            else
            {
                start = mid + 1;
            }
        }
        return ans;
    }

    public boolean canEat(int[] arr, int h, int k)
    {
        long sum = 0;
        for(int e: arr)
        {
            sum += (e+k-1)/k;
        }
     //   System.out.println(sum);
        return sum <= h;
    }
}
