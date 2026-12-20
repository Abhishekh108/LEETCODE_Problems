class Solution {
    int parent[];
    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int root1 = find(x);
        int root2 = find(y);
        if(root1 != root2) {
            parent[root1] = root2;
        }
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        parent = new int[V];
        for(int i = 0; i < V; i++) {
            parent[i] = i;
        }
        for(int i = 0; i < V; i++) {
            for(int neighbour : adj.get(i)) {

                if(i < neighbour) { //undirected graph 

                    int root1 = find(i);
                    int root2 = find(neighbour);

                    if(root1 == root2) {
                        return true;
                    }

                    union(i, neighbour);
                }
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna