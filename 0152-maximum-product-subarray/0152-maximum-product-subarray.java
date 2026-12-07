class Solution {
    public int maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int prefix=1;
        
        for(int i=0;i< nums.length;i++){
            prefix *= nums[i];
            max = Math.max(prefix,max);
            if(prefix==0) prefix=1;
        }
        int suffix=1;
        for(int i=nums.length-1;i>=0;i--){
            suffix *= nums[i];
            max=Math.max(suffix,max);
            if(suffix==0) suffix=1;
        }
        return max;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna