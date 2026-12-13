class Solution {
    public boolean metaStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int first = -1;
        int second = -1;
        int cnt = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                cnt++;
                if (first == -1) {
                    first = i;
                } else {
                    second = i;
                }
            }
        }
        if (cnt != 2) {
            return false;
        }
        return s1.charAt(first) == s2.charAt(second) && s1.charAt(second) == s2.charAt(first);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna