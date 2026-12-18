class Solution {
    public int[][] adjToMat(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int arr[][]= new int[adj.size()][adj.size()];
        
        for(int i = 0; i <adj.size(); i++) {
            for(int j : adj.get(i)) {
                arr[i][j] = 1;
            }
        }
        return arr;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna