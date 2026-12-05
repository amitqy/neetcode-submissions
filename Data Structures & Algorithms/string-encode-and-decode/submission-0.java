class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            int length = s.length();
            sb.append(length).append('#').append(s);
        }
        System.out.println(sb.toString());
        return sb.toString();
        // 5#Hello5#World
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
