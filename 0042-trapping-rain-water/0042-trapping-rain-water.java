class Solution {
    public int trap(int[] height) {
        int leftmax[]=new int [height.length];
        int rightmax[]= new int [height.length];
        int maxwater=0;
        int n= height.length;
        leftmax[0] = height[0];
        for(int i = 1; i < height.length; i++) {
            leftmax[i] = Math.max(leftmax[i-1], height[i]);
        }

        //right maximum
        rightmax[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--) {
            rightmax[i] = Math.max(rightmax[i+1], height[i]);
        }

        // min(leftmax , rightmax)- hight of own
        for(int i=0;i<height.length;i++){
            int h=Math.min(leftmax[i],rightmax[i]);
            maxwater += h-height[i];
        }
        return maxwater;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna