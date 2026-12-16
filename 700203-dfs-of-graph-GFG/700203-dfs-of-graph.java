class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>>adj) {
        // code here
        ArrayList<Integer> ans= new ArrayList<>();
        boolean visited[]= new boolean[adj.size()];
        int n=adj.size();
        helper(adj,ans,visited,0,n);
        return ans;
    }
    public void helper(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans,boolean visited[],int start,int n){
        
        visited[start]=true;
        ans.add(start);
        // for(int i=0;i<n;i++){
        //     // if((adj.get(start)).get(i)==1 && visited[i]==false){
        //     //     helper(adj,ans,visited,i,n);
        //     // } //its for adj matrix . 
        //     //adj lsit only contain  the connected element
            
        // }
        for(int i : adj.get(start)){   //[2, 3, 1]
            if(!visited[i]){        //    i
                helper(adj,ans,visited,i,n);
            }
        }
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna