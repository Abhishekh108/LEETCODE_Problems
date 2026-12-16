class Solution {
    boolean visited[];

    public void dfs(ArrayList<ArrayList<Integer>> adj, int start, int dest, List<List<Integer>> ans, List<Integer> al) {
        if(visited[start]) return;
        al.add(start);
        visited[start] = true;
        if(start == dest) {
            ans.add(new ArrayList<>(al));
            al.remove(al.size()-1);
            visited[start] = false;
            return;
        }

        for(int i : adj.get(start)) {
            if(!visited[i]) {
                dfs(adj, i, dest, ans, al);
            }
        }

        al.remove(al.size()-1);
        visited[start] = false;
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        int n = graph.length;

        // Convert graph into adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < n; i++) {
            for(int j : graph[i]) {
                adj.get(i).add(j);
            }
        }
        visited = new boolean[n];
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> al = new ArrayList<>();
        dfs(adj, 0, n-1, ans, al);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna