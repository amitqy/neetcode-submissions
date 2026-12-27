class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('[',']');
        map.put('{','}');
        map.put('(', ')');
        Stack<Character> stk = new Stack<>();
        for(Character c: s.toCharArray())
        {
            if(map.containsKey(c))
            {
                stk.push(c);
            }
            else
            {
                if(!stk.isEmpty() && c == map.get(stk.peek()))
                {
                    stk.pop();
                }
                else
                {
                    return false;
                }
            }
        }
        return stk.isEmpty();
    }
}
