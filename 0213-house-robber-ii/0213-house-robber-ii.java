class Solution {
    public int maxamount(int arr[], int idx, int start, int end) {

        int dp[] = new int[arr.length];
        Arrays.fill(dp, -1);

        return find(arr, idx, end, dp);
    }

    public int find(int arr[], int idx, int end, int dp[]) {

        if(idx > end) return 0;

        if(dp[idx] != -1) return dp[idx];

        int pick = arr[idx] + find(arr, idx+2, end, dp);
        int npick = find(arr, idx+1, end, dp);

        dp[idx] = Math.max(pick, npick);

        return dp[idx];
    }

    public int rob(int[] arr) {

        int n = arr.length;

        if(n == 1) return arr[0];

        int including_start = maxamount(arr, 0, 0, n-2);
        int including_end = maxamount(arr, 1, 1, n-1);

        return Math.max(including_start, including_end);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna