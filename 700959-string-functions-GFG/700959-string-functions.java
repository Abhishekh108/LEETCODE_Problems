class Solution {
    public String trim(String s1) {
        return s1.trim();
    }
    public int exists(String s1, String s2) {
        return s1.indexOf(s2);
    }
    public String titleIt(String s1) {
        String ans = "";
        boolean start = true;
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (c == ' ') {
                ans = ans + c;
                start = true;
            } else if (start) {
                ans = ans + Character.toUpperCase(c);
                start = false;
            } else {
                ans = ans + c;
            }
        }
        return ans;
    }
    public String casesSwap(String s1) {
        String ans = "";
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (c >= 'a' && c <= 'z') {
                ans = ans + Character.toUpperCase(c);
            } else if (c >= 'A' && c <= 'Z') {
                ans = ans + Character.toLowerCase(c);
            } else {
                ans = ans + c;
            }
        }
        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna