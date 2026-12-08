class Solution {
    public int minimumAverageDifference(int[] nums) {
              int n = nums.length;
        long total = 0;
        for (int num : nums) {
            total += num;
        }
        long presum = 0;
        long min = Long.MAX_VALUE;
        int minidx = 0;
        for (int i = 0; i < n; i++) {
            presum += nums[i];
            long suffsum = total - presum;
            long leftavg = presum / (i + 1);
            long rightavg = (i == n - 1) ? 0 : suffsum / (n - i - 1);
            long absdiff = Math.abs(leftavg - rightavg);
            if (absdiff < min) {
                min = absdiff;
                minidx = i;
            }
        }
        return minidx;  
    }
}