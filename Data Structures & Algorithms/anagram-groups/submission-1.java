class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for(String s: strs)
        {
            char[] chars = new char[26];
            for(char c: s.toCharArray())
            {
                chars[c-'a']++;
            }
            String hash = new String(chars);
            if(!map.containsKey(hash))
            {
                map.put(hash, new ArrayList<>());
            }
            map.get(hash).add(s);
        }
        for(String hash: map.keySet())
        {
            ans.add(map.get(hash));
        }
        return ans;
    }
}
