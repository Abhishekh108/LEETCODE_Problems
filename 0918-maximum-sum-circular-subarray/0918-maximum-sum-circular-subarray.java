class Solution {
    public int maxSubarraySumCircular(int[] arr) {

        int total = 0;

        int maxSum = arr[0];
        int minSum = arr[0];

        int currMax = 0;
        int currMin = 0;

        for(int i = 0; i < arr.length; i++) {

            total += arr[i];

            currMax = Math.max(arr[i], currMax + arr[i]);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(arr[i], currMin + arr[i]);
            minSum = Math.min(minSum, currMin);
        }

        // All elements are negative
        if(maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, total - minSum);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna