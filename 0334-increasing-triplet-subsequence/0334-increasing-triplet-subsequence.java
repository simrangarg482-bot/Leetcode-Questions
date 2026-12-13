class Solution {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;
        for(int i=0; i<nums.length; i++) {
            int element = nums[i];
            if(element<=first) {
                first = element;
            } else if (element<=second) {
                second = element;
            } else {
                third = element;
                return true;
            }
        }
        return false;
    }
}