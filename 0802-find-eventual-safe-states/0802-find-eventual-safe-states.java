class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        // Reverse the graph
        for(int i = 0; i < graph.length; i++) {
            for(int j = 0; j < graph[i].length; j++) {
                adj.get(graph[i][j]).add(i);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int indeg[] = new int[n];
        // Calculate indegree
        for(ArrayList<Integer> al : adj) {
            for(int i : al) {
                indeg[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        // Add terminal nodes (indegree 0)
        for(int i = 0; i < n; i++) {
            if(indeg[i] == 0) {
                q.add(i);
            }
        }
        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for(int i : adj.get(node)) {
                indeg[i]--;
                if(indeg[i] == 0) {
                    q.add(i);
                }
            }
        }

        Collections.sort(ans);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna