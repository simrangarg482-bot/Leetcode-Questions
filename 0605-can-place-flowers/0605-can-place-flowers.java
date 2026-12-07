class Solution {
    public boolean canPlaceFlowers(int[] nums, int n) {
        if (n == 0) return true;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                boolean emptyLeft = (i == 0) || (nums[i - 1] == 0);
                boolean emptyRight = (i == nums.length - 1) || (nums[i + 1] == 0);
                if (emptyLeft && emptyRight) {
                    nums[i] = 1;
                    n--;
                    if (n == 0) return true;
                }
            }
        }
        return false;
    }
}
