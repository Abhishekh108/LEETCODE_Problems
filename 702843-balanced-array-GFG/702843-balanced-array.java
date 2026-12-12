class Solution {
    public int minValueToBalance(List<Integer> arr) {
        // code here
        int mid1=0;
        int total=0;
        int n=arr.size();
        for(int i=0;i<n;i++){
            if(i<n/2){
                mid1+=arr.get(i);
            }
            total+=arr.get(i);
        }
        return Math.abs(mid1-(total-mid1));
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna