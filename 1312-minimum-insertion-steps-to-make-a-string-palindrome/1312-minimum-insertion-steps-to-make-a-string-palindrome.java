class Solution {
    public int helper(StringBuilder s1, StringBuilder s2, int m, int n, int [][] dp) {
        if(m < 0 || n < 0) return 0;
        if(dp[m][n] != -1) return dp[m][n];
        if(s1.charAt(m) == s2.charAt(n)) {
            return dp[m][n] = 1 + helper(s1, s2, m-1, n-1, dp);
        } else {
            return dp[m][n] = Math.max(helper(s1, s2, m-1, n, dp), helper(s1, s2, m, n-1, dp));
        }
    }
    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }
    public int minInsertions(String s) {
        StringBuilder s1 = new StringBuilder(s);
        StringBuilder s2 = new StringBuilder(reverse(s));
        int m = s1.length();
        int n = s2.length();
        int [][] dp = new int[m][n];
        for(int i=0; i<dp.length; i++) {
            for(int j=0; j<n; j++) {
                dp[i][j] = -1;
            }
        }
        int len = helper(s1, s2, m-1, n-1, dp);
        return m - len;
    }
}