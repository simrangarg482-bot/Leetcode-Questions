class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int minIndex = 0;
        long minDiff = Long.MAX_VALUE;
        // Use long to prevent 32-bit integer overflow (max sum can be 10^10)
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }  
        long prefixSum = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            // Calculate floor-rounded averages
            long prefixAvg = prefixSum / (i + 1);
            long suffixAvg = (i == n - 1) ? 0 : suffixSum / (n - 1 - i);
            long diff = Math.abs(prefixAvg - suffixAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}
