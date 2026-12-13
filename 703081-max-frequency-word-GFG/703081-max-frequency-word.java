class Solution {
    public String maximumFrequency(String s) {
        String[] words = s.trim().split(" ");
        String ans = "";
        int max = 0;
        for (int i = 0; i < words.length; i++) {
            int cnt = 0;
            for (int j = 0; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    cnt++;
                }
            }
            if (cnt > max) {
                max = cnt;
                ans = words[i];
            }
        }
        return ans + " " + max;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna