class Solution {
    static boolean checkTogether(String s) {
        int x=s.indexOf('0');
        if(x==-1) return true;

        int y=s.lastIndexOf('0');

        for(int i=x;i<=y;i++){
            if(s.charAt(i)=='1') return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna