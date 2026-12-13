class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int start = 0, end = 0, n = s.length(), ans = 0;
        while (end < n) {
            char cc = s.charAt(end);
            map.put(cc, map.getOrDefault(cc, 0) + 1);
            while (k < (end - start + 1) - getMaxFreq(map)) {
                char sc = s.charAt(start++);
                map.put(sc, map.get(sc)-1);
                if(map.get(sc) == 0)
                    map.remove(sc);
            }
            ans = Math.max(ans, (end-start+1));
            end++;
        }
        return ans;
    }
    public int getMaxFreq(HashMap<Character, Integer> map) {
        if (map == null || map.isEmpty()) {
            return 0;
        }

        int max = Integer.MIN_VALUE;
        for (int freq : map.values()) {
            if (freq > max) {
                max = freq;
            }
        }
        return max;
    }
}
