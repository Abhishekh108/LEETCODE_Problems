class Solution {
    public ArrayList<Integer> maxAdj(int[] arr) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        int i=0;
        while(i<arr.length-1){
            if(arr[i]<arr[i+1]){
                ans.add(arr[i+1]);
            }
            else{
                ans.add(arr[i]);
            }
            i++;
        }
        return ans;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna