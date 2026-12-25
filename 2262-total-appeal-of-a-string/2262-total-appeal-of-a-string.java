class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long result = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            int leftStart = i - last[ch];
            int rightEnd = n - i;
            result += 1L * leftStart * rightEnd;
            last[ch] = i;
        }
        return result;
    }
}