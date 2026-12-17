class Solution {
 int dir[][] = {{0,1},{0,-1},{1,0},{-1,0}};
    public void dfs(int r, int c, int heights[][], boolean vis[][]) {
        vis[r][c] = true;
        for(int i = 0; i < 4; i++) {
            int nr = r + dir[i][0];
            int nc = c + dir[i][1];
            if(nr >= 0 && nc >= 0 && nr < heights.length && nc < heights[0].length
                && !vis[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                dfs(nr, nc, heights, vis);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        boolean pacific[][] = new boolean[n][m];
        boolean atlantic[][] = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            dfs(i, 0, heights, pacific);
            dfs(i, m-1, heights, atlantic);
        }
        for(int j = 0; j < m; j++) {
            dfs(0, j, heights, pacific);
            dfs(n-1, j, heights, atlantic);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(pacific[i][j] && atlantic[i][j]) {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(i);
                    temp.add(j);
                    ans.add(temp);
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna