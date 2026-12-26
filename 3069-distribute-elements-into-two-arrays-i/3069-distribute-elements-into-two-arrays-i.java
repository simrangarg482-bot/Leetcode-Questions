class Solution {
    public int[] resultArray(int[] nums) {
        List<Integer> ans1 = new ArrayList<>();
        List<Integer> ans2 = new ArrayList<>();
        ans1.add(nums[0]);
        ans2.add(nums[1]);
        for(int i=2; i<nums.length; i++) {
            if(ans1.get(ans1.size()-1) > ans2.get(ans2.size()-1)) {
                ans1.add(nums[i]);
            } else {
                ans2.add(nums[i]);
            }
        }
        int [] res = new int[nums.length];
        int j = 0;
        for(int i=0; i<ans1.size(); i++) {
            res[j++] = ans1.get(i);
        }
        for(int i=0; i<ans2.size(); i++) {
            res[j++] = ans2.get(i);
        }
        return res;
    }
}