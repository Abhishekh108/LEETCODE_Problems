class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max=0;
         int i=0; int j=nums.length-1;
         while(i<=j){
            max=Math.max(max,nums[i]+nums[j]);
            i++;
            j--;
         }
         return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna