class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int idx = mp.get(oldVal);
            nums[idx] = newVal;
            mp.remove(oldVal);
            mp.put(newVal, idx);
        }
        return nums;
    }
}