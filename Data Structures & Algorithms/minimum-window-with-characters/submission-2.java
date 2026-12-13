class Solution {
    public String minWindow(String s, String t) {
      HashMap<Character, Integer> map1 = new HashMap<>();
      HashMap<Character, Integer> map2 = new HashMap<>();
      int start = 0, end = 0, n = s.length();
      int minL = n;
      String ans = "";
      for(char c: t.toCharArray())
      {
        map2.put(c, map2.getOrDefault(c,0)+1);
      }

      while(end < n)
      {
        char cc = s.charAt(end);
        map1.put(cc, map1.getOrDefault(cc,0)+1);
        while(check(map1, map2))
        {  
            String temp = s.substring(start, end+1);
            //System.out.println(s.substring(start, end+1));
            if(minL >= temp.length())
            {
                ans = temp;
                minL = ans.length();
            }
            char sc = s.charAt(start);
            map1.put(sc, map1.get(sc)-1);
            if(map1.get(sc) == 0)
                map1.remove(sc);
            start++;
        }
        end++;
      }
      return ans;
    }


    public boolean check(HashMap<Character, Integer> map1, HashMap<Character, Integer> map2)
    {
        for(char c: map2.keySet())
        {
            if(!(map1.containsKey(c) && map1.get(c) >= map2.get(c)))
            {
                return false;
            }
        }
        return true;
    }
}
