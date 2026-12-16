class Solution {
    public int orangesRotting(int[][] grid) {
        int minutes=0;
        int fresh=0;
        int n=grid.length;
        int m=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1) fresh++;
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }
        if(fresh==0) return 0;
        if(q.isEmpty()) return -1;

        int dir[][]={{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int curr[]=q.poll();
                
                for(int d[]:dir){
                    int nr=curr[0]+d[0];
                    int nc=curr[1]+d[1];
                    if(nr>=0 && nc>=0 && nr<n && nc<m && grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        q.add(new int[]{nr,nc});
                        fresh--;
                        q.add(new int[]{nr,nc});
                    }
                }
            }

             minutes++;
        }
        if(fresh>0) return -1;
        return minutes-1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna