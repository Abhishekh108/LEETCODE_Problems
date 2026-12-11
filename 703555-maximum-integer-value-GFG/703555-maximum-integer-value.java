class Solution {
    public long maximumIntegerValue(String s) {
        long ans=s.charAt(0)-'0';

        for(int i=1;i<s.length();i++){
            int num=s.charAt(i)-'0';

            ans=Math.max(ans+num,ans*num);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna