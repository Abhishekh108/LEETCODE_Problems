class Solution {
    public int longestOnes(int[] nums, int k) {
        // Sliding window approach:
        // i = left boundary, j = right boundary.
        // zero counts the number of zeros in the current window.
        // max stores the maximum length of a valid window (zeros <= k).
        int i=0;
         int j=0;
          int zero= 0;
          int max=0;
        // Expand the window by moving j.
        while(j<nums.length){
            if(nums[j]==0) {
                zero++;
               // j++;
            }

            // else if (nums[j]==1){
            //     j++;
            // }
            // If zeros exceed k, shrink from the left by moving i.
            while(zero>k){
                if(nums[i]==0){
                    zero--;
                }
                i++;
            }
            // Update max window size.
            max=Math.max(j-i+1,max);
            j++;
        }
        // Time Complexity: O(n) - each element is visited at most twice.
        // Space Complexity: O(1) - only constant extra space used.
        // This is optimal for this problem; no further asymptotic improvement is possible.
        // Minor note: j++ is duplicated in both branches; you could move it after the if-else for brevity.
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna