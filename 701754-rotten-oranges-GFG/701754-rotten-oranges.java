class Solution {
    public int orangesRot(int[][] mat) {
        // code here
        int fresh=0;
        int time=0;
        int n=mat.length;
        int m=mat[0].length;
        Queue<int[]> q= new LinkedList<>();
        
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1) fresh++;
                if(mat[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }
        if(fresh==0) return 0;
        if(q.isEmpty()) return -1;
        
        int dir[][]={{1,0},{-1,0},{0,1},{0,-1}};
        
        while(!q.isEmpty()){
            
            int size=q.size();
            for(int i=0;i<size;i++){//kettna ba sab ekka dhai chali ekka me count hoi
                 int curr[]= q.poll(); //level wise me for k niche
                 for(int d[] : dir){
                     int nr=curr[0]+d[0];
                     int nc=curr[1]+d[1];
                     
                     if(nr>=0 && nc>=0 && nr<n && nc<m && mat[nr][nc]==1){
                         fresh--;
                         mat[nr][nc]=2;
                         q.add(new int[]{nr,nc});

                     }
                 }
            }
            time++;
        }
        if(fresh>0) return -1;
        return time-1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna