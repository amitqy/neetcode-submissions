class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] ans = new int[k];
        List<List<Integer>> list = new ArrayList<>();
        int curr = k, idx = 0;
        for(int e: nums)
        {
            map.put(e, map.getOrDefault(e,0)+1);
            list.add(new ArrayList<>());
        }
        for(int e: map.keySet())
        {
            int freq = map.get(e);
            list.get(freq-1).add(e);
        }

        for(int i = list.size()-1; i >= 0; i--)
        {
            List<Integer> temp = list.get(i);
            for(int e: temp)
            {
                if(k > 0)
                {
                    ans[idx++] = e;
                    k--;
                }
            }
        }
        return ans;
    }
}
