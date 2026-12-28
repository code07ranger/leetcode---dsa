class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries.length == 0 || duration == 0) {
            return 0;
        }
        int td = 0;
        for (int i = 0; i < timeSeries.length - 1; i++) {
            td += Math.min(timeSeries[i + 1] - timeSeries[i], duration);
        }
    return td + duration;
    }
}