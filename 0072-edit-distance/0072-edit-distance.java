class Solution {
    public int helper(StringBuilder s1, StringBuilder s2, int m, int n, int [][] dp) {
        if(m < 0) return n+1;
        if(n < 0) return m+1;
        if(dp[m][n] != -1) return dp[m][n];
        if(s1.charAt(m) == s2.charAt(n)) {
            return dp[m][n] = helper(s1, s2, m-1, n-1, dp);
        } else {
            return dp[m][n] = 1 + Math.min(helper(s1, s2, m-1, n-1, dp), Math.min(helper(s1, s2, m-1, n, dp), helper(s1, s2, m, n-1, dp)));
        }
    }
    public int minDistance(String word1, String word2) {
        StringBuilder s1 = new StringBuilder(word1);
        StringBuilder s2 = new StringBuilder(word2);
        int m = s1.length();
        int n = s2.length();
        int [][] dp = new int[m][n];
        for(int i=0; i<dp.length; i++) {
            for(int j=0; j<dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }
        return helper(s1, s2, m-1, n-1, dp);
    }
}