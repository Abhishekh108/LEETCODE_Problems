class Solution {
    boolean visited[];
    public void dfs(int graph[][],int start, int dest,List<List<Integer>> ans, List<Integer> al){
        if(visited[start]) return ;
        al.add(start);
        visited[start]=true;
        if(start==dest){
           ans.add(new ArrayList<>(al));
           al.remove(al.size()-1);
           visited[start]=false;
           return;
        }

        for(int i=0;i<graph[start].length;i++){
            int node = graph[start][i];
            if(visited[node] !=true){
                dfs(graph,node,dest,ans,al);

            }
        }
        al.remove(al.size()-1);
        visited[start]= false;
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int n=graph.length;
        visited= new boolean[n];
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> al= new ArrayList<>();
        dfs(graph,0,n-1,ans, al);
        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna