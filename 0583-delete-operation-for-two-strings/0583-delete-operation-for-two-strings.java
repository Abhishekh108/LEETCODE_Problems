class Solution {
    int dp[][];

    public int find(String s1, String s2, int i, int j) {

        if(i == s1.length()) {
            return s2.length() - j;
        }

        if(j == s2.length()) {
            return s1.length() - i;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = find(s1, s2, i+1, j+1);
        }
        else {
            int a = 1 + find(s1, s2, i+1, j);
            int b = 1 + find(s1, s2, i, j+1);

            return dp[i][j] = Math.min(a, b);
        }
    }

    public int minDistance(String word1, String word2) {

        dp = new int[word1.length()][word2.length()];

        for(int i[] : dp) {
            Arrays.fill(i, -1);
        }

        return find(word1, word2, 0, 0);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna