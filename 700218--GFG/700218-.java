class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int V=adj.size();
        boolean visited[]= new boolean[V];
        
        for(int i=0;i<V;i++){
            boolean inrecursion[]= new boolean[V];
            
            if(!visited[i]){
                if(dfs(adj,i,visited,inrecursion))
                return true;
            }
            
        }
        return false;
        
    }
    
    public boolean dfs(ArrayList<ArrayList<Integer>> adj,int start,boolean visited[],boolean inrecursion[]){
        visited[start]= true;
        
        inrecursion[start]= true;
        
        for(int next : adj.get(start)){
            
            if(!visited[next]){
                if(dfs(adj,next,visited,inrecursion)){
                    return true;
                }
            }
            //if  next already visisted
            else if( inrecursion[next]){
                return true;
            }
        }
        
        inrecursion[start]=false;
        
        return false;
        
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna