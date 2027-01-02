class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        // khans algorith // topological sort an BFS
        
        int indegree[] =new int [adj.size()];
        Queue<Integer> q= new LinkedList<>();
        
         int count =0;
        for(ArrayList<Integer> al:adj){
            for(int i: al){
                indegree[i]++;
            }
        }
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
                count++;
            }
        }
        while(!q.isEmpty()){
            int node= q.poll();
            for(int i: adj.get(node)){
                indegree[i]--;
                if(indegree[i]==0){
                    q.add(i);
                    count++;
                }
            }
        }
        if(count != adj.size()){
            return true;
        }
        return false;
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna