class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int V= adj.size();
        int parent[]= new int[V];
        Arrays.fill(parent,-1);
        Queue<Integer> q= new LinkedList<>();
        
        for(int i=0;i<V;i++){
            if(parent[i] ==-1){
                parent[i]=i;
            q.add(i);
            }
            
            while(!q.isEmpty()){
                 int curr = q.poll();
                 for(int next: adj.get(curr)){
                     if(parent[next] ==-1){
                         parent[next]=curr;
                         q.add(next);
                     }
                     else{
                         if(parent[curr] != next){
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