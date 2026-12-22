class Solution {

    public int maxamount(int arr[], int idx, int end, int dp[]) {

        if(idx > end) return 0;

        if(dp[idx] != -1) return dp[idx];

        int pick = arr[idx] + maxamount(arr, idx+2, end, dp);
        int npick = maxamount(arr, idx+1, end, dp);

        dp[idx] = Math.max(pick, npick);

        return dp[idx];
    }

    public int rob(int[] arr) {

        int n = arr.length;

        if(n == 1) return arr[0];

        int dp1[] = new int[n];
        int dp2[] = new int[n];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int including_start = maxamount(arr, 0, n-2, dp1);
        int including_end = maxamount(arr, 1, n-1, dp2);

        return Math.max(including_start, including_end);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna