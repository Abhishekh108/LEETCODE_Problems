class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum=0;
        int minsum=nums[0];
        int maxsum=nums[0];
        int sum1=0;
        int sum2=0;
        for(int i=0;i<nums.length;i++){
            sum1=Math.max(nums[i],sum1+nums[i]);
            maxsum=Math.max(maxsum,sum1);

            sum2=Math.min(nums[i],sum2+nums[i]);
            minsum=Math.min(minsum, sum2);

            totalsum +=nums[i];
        }
        if(maxsum<0) return maxsum;
        return Math.max(maxsum, totalsum-minsum);




        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna