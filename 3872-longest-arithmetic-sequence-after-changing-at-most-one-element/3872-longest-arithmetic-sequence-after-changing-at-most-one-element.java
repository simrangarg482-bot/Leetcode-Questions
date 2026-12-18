class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        // left[i]: length of the longest arithmetic subarray ending at index i
        int[] left = new int[n];
        Arrays.fill(left, 2);
        left[0] = 1;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
                ans = Math.max(ans, left[i]);
            }
        }
        // right[i]: length of the longest arithmetic subarray starting at index i
        int[] right = new int[n];
        Arrays.fill(right, 2);
        right[n - 1] = 1;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
                ans = Math.max(ans, right[i]);
            }
        }
        // Try replacing nums[i] at every index i
        for (int i = 0; i < n; i++) {
            // 1. Extend the arithmetic subarray ending at i - 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // 2. Extend the arithmetic subarray starting at i + 1
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // 3. Bridge both left and right subarrays by replacing nums[i]
            if (i > 0 && i < n - 1) {
                long totalDiff = (long) nums[i + 1] - nums[i - 1];
                if (totalDiff % 2 == 0) {
                    long d = totalDiff / 2;
                    int leftLen = (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rightLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }
        return ans;
    }
}