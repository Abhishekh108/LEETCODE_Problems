class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int color[]=new int[n];
        Arrays.fill(color,-1);

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(color[i]==-1){
                q.add(i);
                color[i]=0;
                while(!q.isEmpty()){
                    int curr=q.poll();
                    for(int next : graph[curr]){
                        if(color[next] == -1){ //not visited
                            color[next]= 1-color[curr];
                            q.add(next);

                        }
                         if(color[curr]==color[next]){
                            return false;
                        }
                    }
                }
            }
        }
        for(int ele: color){
            System.out.println(ele);
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna