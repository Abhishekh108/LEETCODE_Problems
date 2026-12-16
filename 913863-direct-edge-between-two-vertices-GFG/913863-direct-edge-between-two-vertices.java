class Solution {
    public boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        for(int i = 0; i < adj.get(u).size(); i++) {
            if(adj.get(u).get(i) == v) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna