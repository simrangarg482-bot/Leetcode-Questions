class Solution {
    public String Lcs(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        StringBuilder sb = new StringBuilder("");
        int [][] dp = new int[m+1][n+1];
        for(int i=1; i<=m; i++) {
            for(int j=1; j<=n; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        int i = m;
        int j = n;
        while(i > 0 && j > 0) {
            if(s1.charAt(i-1) == s2.charAt(j-1)){
                sb.append(s1.charAt(i-1));
                i--;
                j--;
            } else {
                if(dp[i-1][j] > dp[i][j-1]) i--;
                else j--;
            }
        }
        sb.reverse();
        return sb.toString();
    }
    public String shortestCommonSupersequence(String str1, String str2) {
        int i = 0; // for str1
        int j = 0; // for str2
        int k = 0; // for lcs
        int m = str1.length();
        int n = str2.length();
        String lcs = Lcs(str1, str2);
        StringBuilder ans = new StringBuilder("");
        while(i < m && j < n && k < lcs.length()) {
            while(i < m && str1.charAt(i) != lcs.charAt(k)) {
                ans.append(str1.charAt(i));
                i++;
            }
            while(j < n && str2.charAt(j) != lcs.charAt(k)) {
                ans.append(str2.charAt(j));
                j++;
            }
        ans.append(lcs.charAt(k));
        k++;
        i++;
        j++;
        }
        while(j < n) {
            ans.append(str2.charAt(j));
            j++;
        }
        while(i < m) {
            ans.append(str1.charAt(i));
            i++;
        }
        return ans.toString();
    }
}