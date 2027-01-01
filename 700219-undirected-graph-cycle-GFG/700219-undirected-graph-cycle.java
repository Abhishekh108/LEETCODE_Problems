class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int parent[] = new int[V];
        Arrays.fill(parent, -1);
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < V; i++) {
            if(parent[i] == -1) {
                parent[i] = i;
                q.add(i);
                while(!q.isEmpty()) {
                    int node = q.poll();
                    for(int neighbour : adj.get(node)) {
                        if(parent[neighbour] == -1) {
                            parent[neighbour] = node;
                            q.add(neighbour);
                        }
                        else if(parent[neighbour] != -1 &&neighbour != parent[node]) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna