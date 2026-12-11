class Solution {
    public int product(int arr[]) {
        // code here
        long product =1;
        for(int i:arr){
            product =((product%1000000007)*(i%1000000007))%1000000007;
        }
        return (int)product;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna