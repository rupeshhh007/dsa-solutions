class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        
        for (int step = 0; step < k; step++) {
            int[] updated = Arrays.copyOf(nums, n);
            
            for (int i = 0; i < n; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i] += 1;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    updated[i] -= 1;
                }
            }
            
            nums = updated;
        }
        
        return nums;
    }
}