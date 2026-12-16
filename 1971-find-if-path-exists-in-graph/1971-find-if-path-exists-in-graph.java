class Solution {
    boolean visited[];

    public boolean validPath(int n,int[][] edges,int source,int destination){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int arr[]:edges){
            int u=arr[0];
            int v=arr[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        visited=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        q.add(source);
        visited[source]=true;
        while(!q.isEmpty()){
            int curr=q.poll();
            if(curr==destination){
                return true;
            }
            for(int i:adj.get(curr)){
                if(!visited[i]){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna