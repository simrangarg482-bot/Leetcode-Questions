class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if((ch == 'a' && st.size() > 0 && st.peek() == 'z') || (ch == 'z' && st.size() > 0 && st.peek() == 'a')) {
                st.pop();
            }
            else if(!st.isEmpty() && Math.abs(st.peek() - ch) == 1) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();
        while(st.size() > 0) {
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}