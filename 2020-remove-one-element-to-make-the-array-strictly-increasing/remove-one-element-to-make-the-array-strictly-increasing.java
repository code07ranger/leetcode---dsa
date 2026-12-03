class Solution {
    public boolean canBeIncreasing(int[] nums) {
        boolean chk = false;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] >= nums[i]) {
                if (chk) {
                    return false;
                }
                chk = true;
                if (i > 1 && nums[i - 2] >= nums[i]) {
                    nums[i] = nums[i - 1];
                }
            }
        }
        return true; 
    }
}