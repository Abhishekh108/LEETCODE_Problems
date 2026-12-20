class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int indegree[] = new int[numCourses];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for(int edge[] : prerequisites) {
            int u = edge[0];
            int v = edge[1];

            adj.get(v).add(u);
        }

        // Calculate indegree separately
        for(int i = 0; i < numCourses; i++) {
            for(int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for(int adjNode : adj.get(node)) {
                indegree[adjNode]--;
                if(indegree[adjNode] == 0) {
                    q.add(adjNode);
                }
            }
        }

        if(ans.size() != numCourses) {
            return new int[0];
        }

        int result[] = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna