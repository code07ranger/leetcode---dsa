class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] p=new int[1000001];
        for(int i=0;i<nums.length;i++){
            p[nums[i]]=i;
        }
        for(int[] op:operations){
            int old= op[0];
            int ne=op[1];
            int idx=p[old];
            nums[idx] = ne;
            p[ne] = idx;
        }
      return nums;
    }
}