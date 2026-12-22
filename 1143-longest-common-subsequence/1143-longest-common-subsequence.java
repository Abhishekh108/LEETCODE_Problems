class Solution {
   
    public int longestCommonSubsequence(String text1, String text2) {
        int dp[][] = new int[text1.length()][text2.length()];
        for( int i[]: dp){
            Arrays.fill(i,-1);
        }
        return helper(text1,text2,0,0,dp);    
    }
    int helper(String text1, String text2,int i, int j,int[][]dp){
        if(i>=text1.length()){
            return 0;
        }
        
        if(j>=text2.length()){
            return 0;
        }
        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        if(text1.charAt(i)==text2.charAt(j)){
           return 1+helper(text1,text2,i+1,j+1,dp);
        }
        int a = helper(text1,text2,i+1,j,dp) ;
        int b = helper(text1,text2,i,j+1,dp) ;
        
        return dp[i][j]=Math.max(a,b);
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna