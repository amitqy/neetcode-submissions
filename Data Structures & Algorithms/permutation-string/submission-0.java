class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> map = new HashMap<>();
        int start = 0, end = 0, n = s2.length(), ans = 0, k = s1.length();
        char chars2[] = new char[26];
        for(char c: s1.toCharArray())
        {
            chars2[c-'a']++;
        }
        char chars[] = new char[26];
        while(end < n)
        {
            char cc = s2.charAt(end);
            if(end - start + 1 < k)
            {
                chars[cc-'a']++;
            }
            else
            {
                chars[cc-'a']++;
                if(new String(chars).equals(new String(chars2)))
                {
                    return true;
                }
                chars[s2.charAt(start++)-'a']--;
            }
            end++;
        }
        return false;
    }
}
