class Solution {
    Boolean [] dp;
    public boolean helper(int i, int[] nums, Boolean [] dp) {
        if(i >= nums.length - 1) return true;
        if(dp[i] != null) return dp[i];
        for(int jump = 1; jump <= nums[i]; jump++) {
            if(helper(i + jump, nums, dp))
                return dp[i] = true;
        }
        return dp[i] = false;
    }
    public boolean canJump(int[] nums) {
        dp = new Boolean[nums.length];
        return helper(0, nums, dp);
    }
}