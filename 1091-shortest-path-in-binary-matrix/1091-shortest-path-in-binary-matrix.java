class Solution {
    public int shortestPathBinaryMatrix(int[][] arr) {
        
        int n= arr[0].length;
        if(arr[0][0] != 0 || arr[n-1][n-1] !=0) return -1;
        
        int direction[][]= {{-1,0},{1,0},{0,-1},{0,1},{1,1},{-1,1},{1,-1},{-1,-1}};
        Queue<int []> q= new LinkedList<>();
        int step=1;

        q.add(new int[]{0,0});
        //visisted
        arr[0][0]=1;

        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int curr[]= q.poll();
                int r=curr[0];
                int c=curr[1];
                //condition
                if(r==n-1 && c==n-1) return step;

                // add o adj matrix
                for(int dir[]:direction){
                    int nr=r+dir[0];
                    int nc=c+dir[1];
                    if(nr>=0 && nc>=0 && nr<n && nc<n && arr[nr][nc]==0){
                        q.add(new int[]{nr,nc});
                        arr[nr][nc]=1;
                    }
                }
            }
            step++;
        }
        return -1;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna