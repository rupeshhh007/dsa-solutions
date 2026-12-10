class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        long minAvg = Long.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            // 0 se i tak (total i + 1 elements) ka floor average
            long avgFirst = prefix[i] / (i + 1);
            
            // i + 1 se n - 1 tak (total n - i - 1 elements) ka floor average
            long avgLast = (i == n - 1) ? 0 : (prefix[n - 1] - prefix[i]) / (n - i - 1);

            long diff = Math.abs(avgFirst - avgLast);
            if (diff < minAvg) {
                minAvg = diff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
