class Solution {
    public long maxArrayValue(int[] nums) { 
        long sum = nums[nums.length - 1];
        for(int i = nums.length - 2; i >= 0; i--) {  
            if(nums[i] <= sum) {
                sum = sum + nums[i];
            }
            else {
                sum = nums[i];
            }
        }
        
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna