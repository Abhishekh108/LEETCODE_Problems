class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int i=0;int j=0;
        int max=0;
        while(j<arr.length){
            while(j<arr.length &&arr[i]==arr[j]){
                j++;
            }
            max=Math.max(j-i,max);
            i=j;
            
        }
        //max=Math.max(j-i,max);
        return max;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna