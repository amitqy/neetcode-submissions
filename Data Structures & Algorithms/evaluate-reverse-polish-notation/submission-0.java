class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> s1 = new Stack<>();
        int ans = 0;
        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                if (s1.size() >= 2) {
                    int a = Integer.parseInt(s1.pop());
                    int b = Integer.parseInt(s1.pop());
                   // System.out.println(a);
                   // System.out.println(b);
                    if (s.equals("*")) {
                        s1.push((b * a) + "");
                    } else if (s.equals("/")) {
                        s1.push((b / a) + "");
                    } else if (s.equals("+")) {
                        s1.push((b + a) + "");
                    } else {
                        s1.push((b - a) + "");
                    }
                }
            } else {
                s1.push(s);
            }
        }
        return Integer.parseInt(s1.peek());
    }
}
