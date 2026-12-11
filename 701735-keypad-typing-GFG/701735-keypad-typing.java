class Solution {
    public String printNumber(String s) {

        String arr[] = {
            "2","2","2",
            "3","3","3",
            "4","4","4",
            "5","5","5",
            "6","6","6",
            "7","7","7","7",
            "8","8","8",
            "9","9","9","9"
        };

        String ans = "";

        for(int i=0;i<s.length();i++){
            ans += arr[s.charAt(i)-'a'];
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna