class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>();
        boolean [] remove = new boolean[s.length()];
        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if(ch == '(') {
                st.push(i);
            } else if(ch == ')') {
                if(st.size() > 0) {
                    st.pop();
                }
             else {
                remove[i] = true;
            }
        }
        }
        while(st.size() > 0) {
            remove[st.pop()] = true;
        }
        StringBuilder sc = new StringBuilder();
        for(int i=0; i<n; i++) {
            if(!remove[i]) {
                sc.append(s.charAt(i));
            }
        }
        return sc.toString();
    }
}