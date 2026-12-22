class Solution {
    int dp[][];
    public int find(String s1, String s2, int i, int j) {
        if(i == s1.length() || j == s2.length()) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = 1+find(s1, s2, i+1, j+1);
        }
        else {
            int a = find(s1, s2, i+1, j);
            int b = find(s1, s2, i, j+1);

            return dp[i][j] = Math.max(a, b);
        }
    }
    public int minDistance(String s1, String s2) {
        dp = new int[s1.length()][s2.length()];
        for(int i[] : dp) {
            Arrays.fill(i, -1);
        }
        int lcs=find(s1, s2, 0, 0);
        return s1.length()+s2.length()-2*lcs;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna