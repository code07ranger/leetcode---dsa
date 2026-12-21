class Solution {
    public int jump(int[] nums) {
        int ans=0;  //total jumps observed
        int st=0,end=0;
        for(int i=0;i<nums.length-1;i++){
            end=Math.max(end,i+nums[i]);
            if(i==st){
                ans++;
                st=end;
            }
        }
     return ans;
    }
}