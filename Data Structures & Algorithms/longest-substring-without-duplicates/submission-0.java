class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int start = 0, end = 0, n = s.length(), ans = 0;
        while(end < n)
        {

            char cc = s.charAt(end);
            map.put(cc, map.getOrDefault(cc,0)+1);
            if(map.get(cc) == 1)
            {
                ans = Math.max(ans, map.size());
            }
            else
            {
                char rc = cc;
                while(map.get(rc) > 1)
                {
                    char sc = s.charAt(start++);
                    map.put(sc, map.get(sc)-1);
                    if(map.get(sc) == 0)
                        map.remove(sc);
                }
            }
            end++;
        }
        return ans;
    }
}
