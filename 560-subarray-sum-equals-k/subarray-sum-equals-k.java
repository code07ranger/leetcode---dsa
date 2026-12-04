class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0;
        for(int st=0;st<nums.length;st++){
            int curr=0;
            for (int end=st;end<nums.length;end++){
                curr+=nums[end];
                  if (curr==k){
                    c++;
                }
            }
        }
    return c;
    }
}