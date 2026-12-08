class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0;
         int j=0;
          int zero= 0;
          int max=0;
        while(j<nums.length){
            if(nums[j]==0) {
                zero++;
                j++;
            }

            else if (nums[j]==1){
                j++;
            }
            while(zero>k){
                if(nums[i]==0){
                    zero--;
                }
                i++;
            }
            max=Math.max(j-i,max);
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna