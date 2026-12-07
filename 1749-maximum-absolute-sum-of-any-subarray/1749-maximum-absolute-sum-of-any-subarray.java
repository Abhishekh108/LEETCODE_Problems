class Solution {
    public int maxAbsoluteSum(int[] arr) {
        int maxsum= arr[0];
        int minsum= arr[0];
        int sum1=0;
        int sum2=0;
        for(int i=0;i<arr.length;i++){
            //sum1+arr[i]
            sum1=Math.max(arr[i],sum1+arr[i]);
            maxsum= Math.max(maxsum,sum1);

            sum2=Math.min(arr[i], sum2+arr[i]);
            minsum=Math.min(minsum,sum2);

        }
        return Math.max(Math.abs(minsum),Math.abs(maxsum));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna