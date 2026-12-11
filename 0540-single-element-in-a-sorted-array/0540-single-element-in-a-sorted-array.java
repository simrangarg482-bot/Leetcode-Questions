class Solution {
    public int singleNonDuplicate(int[] nums) {
        if(nums.length==1) {
            return nums[0];
        } else if(nums[0] != nums[1]) {
            return nums[0];
        } else if(nums[nums.length-1] != nums[nums.length-2]) {
            return nums[nums.length-1];
        } int st = 0;
        int en = nums.length-1;
        while(st<=en) {
            int mid = (st+en)/2;
            if(nums[mid] != nums[mid-1] && nums[mid] != nums[mid+1]) {
                return nums[mid];
            } else if(mid%2!=0) { // if index is odd
                if(nums[mid-1] == nums[mid]) {
                st = mid+1;
                } else {
                    en = mid-1;
                }
            } else { // if index is even
                if(nums[mid] == nums[mid+1]) {
                    st = mid+1;
                } else {
                    en = mid-1;
                }
            }
        }
        return -1;
    }
}