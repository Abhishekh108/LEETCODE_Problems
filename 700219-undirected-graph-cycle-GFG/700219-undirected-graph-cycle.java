class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        boolean visited[]= new boolean[adj.size()];
        
        for(int i=0;i< adj.size();i++){
            if( !visited[i]){
                if(dfs(adj,i,-1,visited)){
                    return true;
                }
            }
        }
        return false;
    }
    //writtting first dfs code then doing modification
    boolean dfs(ArrayList<ArrayList<Integer>> adj, int start , int parent, boolean visited[]){
        //already visited but not parent 
        visited[start]=true;
        
        for( int node :adj.get(start)){
            
            if(node==parent) continue;
            if(visited[node] && node != parent) return true;
           if(dfs(adj,node,start,visited)) return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna