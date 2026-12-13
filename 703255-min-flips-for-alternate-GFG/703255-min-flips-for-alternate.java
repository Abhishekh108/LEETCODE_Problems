class Solution {
    public int minFlips(String s) {
        int cnt1 = 0;
        int cnt2 = 0;
        for (int i = 0; i < s.length(); i++) {
            char want1 = (i % 2 == 0) ? '0' : '1';
            char want2 = (i % 2 == 0) ? '1' : '0';
            if (s.charAt(i) != want1) {
                cnt1++;
            }
            if (s.charAt(i) != want2) {
                cnt2++;
            }
        }
        if (cnt1 < cnt2) {
            return cnt1;
        }
        return cnt2;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna