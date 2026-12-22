class Solution {
    public int find(int arr[][], int dp[][], int i, int j) {
        int m= arr.length;
        int n= arr[0].length;
        if(i >= m || j >= n) return 0;

        if(arr[i][j] == 1) return 0;

        if(i == m-1 && j == n-1) return 1;

        if(dp[i][j] != -1) return dp[i][j];

        int down = find(arr, dp, i+1, j);
        int right = find(arr, dp, i, j+1);

        return dp[i][j] = down + right;
    }

    public int uniquePathsWithObstacles(int[][] arr) {

        int dp[][] = new int[arr.length][arr[0].length];

        for(int i[] : dp) {
            Arrays.fill(i, -1);
        }

        return find(arr, dp, 0, 0);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna