class Solution {
    public int countIslands(ArrayList<String> grid) {

        int n = grid.size();
        int m = grid.get(0).length();

        boolean visited[][] = new boolean[n][m];

        int dir[][] = { {-1, -1}, {-1, 0}, {-1, 1},{0, -1}, {0, 1}, {1, -1},  {1, 0},  {1, 1}
        };

        int count = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid.get(i).charAt(j) == 'L' && !visited[i][j]) {

                    count++;

                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[]{i, j});
                    visited[i][j] = true;

                    while(!q.isEmpty()) {

                        int curr[] = q.poll();

                        int row = curr[0];
                        int col = curr[1];

                        for(int k = 0; k < 8; k++) {

                            int nr = row + dir[k][0];
                            int nc = col + dir[k][1];

                            if(nr >= 0 && nr < n && nc >= 0 && nc < m &&
                               grid.get(nr).charAt(nc) == 'L' &&
                               !visited[nr][nc]) {

                                visited[nr][nc] = true;
                                q.add(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna