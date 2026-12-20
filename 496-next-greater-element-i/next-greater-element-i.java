class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            int target = nums1[i];
            int nxt = -1; //next greater ko chk
            boolean chk = false;
            for (int j = 0; j < nums2.length; j++) {
                if (nums2[j] == target) {
                     chk = true;
                }
                else if (chk && nums2[j] > target) {
                    nxt = nums2[j];
                    break;
                }
            }
        ans[i] = nxt;
        }
    return ans;
    }
}