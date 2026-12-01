class Solution {
    public boolean canChoose(int[][] groups, int[] nums) {
        int i = 0; // index in groups
        int j = 0; // index in nums
        while (i < groups.length && j < nums.length) {
            if (isMatch(groups[i], nums, j)) {
                j += groups[i].length;
                i++;
            } else {
                j++;
            }
        }
        return i == groups.length;
    }
    private boolean isMatch(int[] group, int[] nums, int start) {
        if (start + group.length > nums.length) {
            return false;
        }
        for (int k = 0; k < group.length; k++) {
            if (group[k] != nums[start + k]) {
                return false;
            }
        }
        return true;
    }
}