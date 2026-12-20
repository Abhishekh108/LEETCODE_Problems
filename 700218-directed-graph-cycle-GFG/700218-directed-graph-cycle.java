class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int indegree[] = new int[V];

        // Calculate indegree separately
        for(int i = 0; i < V; i++) {
            for(int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < V; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;

        while(!q.isEmpty()) {

            int node = q.poll();
            count++;

            for(int adjNode : adj.get(node)) {

                indegree[adjNode]--;

                if(indegree[adjNode] == 0) {
                    q.add(adjNode);
                }
            }
        }
        // Cycle detection
        if(count != V) {
            return true;
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna