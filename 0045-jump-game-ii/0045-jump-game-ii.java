class Solution {
    public int helper(int i, int[] nums, int [] dp) {
        if(i >= nums.length - 1) return 0;
        if(dp[i] != -1) return dp[i];
        int ans = Integer.MAX_VALUE;
        for(int jump = 1; jump <= nums[i]; jump++) {
            int next = helper(i + jump, nums, dp);
            if(next != Integer.MAX_VALUE) {
                int take = 1 + next;
                ans = Math.min(ans, take);
            }
        }
        return dp[i] = ans;
    }
    public int jump(int[] nums) {
        int [] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return helper(0, nums, dp);
    }
}