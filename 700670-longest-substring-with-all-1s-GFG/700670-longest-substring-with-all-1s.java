class Solution {
    public int longestSubstring(String s) {
        int count=0;
        int max=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                count++;
                max=Math.max(max,count);
            }
            else{
                count=0;
            }
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna