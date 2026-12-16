class Solution {
    boolean visited[];
    boolean ans=false;

    public void dfs(int node,ArrayList<ArrayList<Integer>>adj,int dest){
        if(visited[node]) return;
        if(ans==true) return;
        if(node==dest){ans=true; return;}
        visited[node]=true;
        for(int i=0;i<adj.get(node).size();i++){
            int neighbour=adj.get(node).get(i);
            dfs(neighbour,adj,dest);
        }
    }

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
        dfs(source,adj,destination);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna