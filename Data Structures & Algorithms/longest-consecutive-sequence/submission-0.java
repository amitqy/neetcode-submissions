class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int e: nums)
        {
            set.add(e);
        }
        int curr =0, ans = 0;
        for(int e: nums)
        {
            if(!set.contains(e-1))
            {
                int start = e;
                while(set.contains(start))
                {
                    curr++;
                    start++;
                }
            }
            ans = Math.max(curr, ans);
            curr = 0;
        }
        return ans;

    }
}
