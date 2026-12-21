class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean vis[] = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        pq.add(new int[]{0, 0});

        int sum = 0;

        while(!pq.isEmpty()) {

            int arr[] = pq.poll();

            int node = arr[0];
            int wt = arr[1];

            if(vis[node]) continue;

            vis[node] = true;
            sum += wt;

            for(int i = 0; i < adj.get(node).size(); i++) {

                int neighbour = adj.get(node).get(i).get(0);
                int weight = adj.get(node).get(i).get(1);

                if(!vis[neighbour]) {
                    pq.add(new int[]{neighbour, weight});
                }
            }
        }

        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna