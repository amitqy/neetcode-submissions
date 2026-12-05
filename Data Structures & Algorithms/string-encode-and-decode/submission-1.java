class Solution {
    public String encode(List<String> strs) {
        /*
            In these questions corner case can be 
            whenever we are parsing characters in a string to
            make them a number, don't assume you will only get
            a single digit number

            Whenever we are incrementing the loop variables, in addition
            to the forloop, remember to adjust for automatic increment of 
            loop when next iteration is run
        */
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            int length = s.length();
            sb.append(length).append('#').append(s);
        }
        System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            StringBuilder sb = new StringBuilder();
            StringBuilder num = new StringBuilder();

            while (i < str.length() && Character.isDigit(str.charAt(i))) {
                num.append(str.charAt(i));
                i++;
            }
            i++;
            int n = Integer.parseInt(num.toString());
            while (n != 0)
            {
                sb.append(str.charAt(i++));
                n--;
            }
            ans.add(sb.toString());
            i--;
        }
        return ans;
    }
}
