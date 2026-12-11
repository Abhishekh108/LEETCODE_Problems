class Solution {
    public boolean isProductEven(ArrayList<Integer> arr) {
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)%2==0){
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna