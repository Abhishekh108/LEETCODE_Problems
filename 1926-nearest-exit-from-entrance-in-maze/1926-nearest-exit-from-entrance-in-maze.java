class Solution {
    public int nearestExit(char[][] arr, int[] entrance) {
        int m=arr.length;
        int n=arr[0].length;
        Queue< int []>q= new LinkedList<>();
        q.add(entrance);
        arr[entrance[0]][entrance[1]]= '+' ;

        int step=0;
        int direction[][]={{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){ //jati size xa tytti patak  poll
                //condition 
                int curr[]= q.poll();
                int r=curr[0];
                int c= curr[1];
                if(curr != entrance){
                    if(r==0 || r==m-1 || c==0 ||c==n-1) return step;
                }
                //check curr neighbour not visisted and put put then 
                for(int d[]:direction){
                    int nr= r+d[0];
                    int nc= c+d[1];
                    if(nr>=0 && nr<m && nc>=0 && nc<n && arr[nr][nc]== '.'){
                        q.add(new int []{nr,nc});
                        arr[nr][nc]= '+';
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