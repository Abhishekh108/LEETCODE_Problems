class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int sum = 0;
        int max = nums[0];
        int min = nums[0];
        int minSum = 0;
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = Math.max(nums[i], sum + nums[i]);
            max = Math.max(max, sum);

            minSum = Math.min(nums[i], minSum + nums[i]);
            min = Math.min(min, minSum);

            total += nums[i];
        }

        if (max < 0)
            return max;

        return Math.max(max, total - min);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna