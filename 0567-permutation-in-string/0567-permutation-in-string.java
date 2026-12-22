class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int freq[] = new int[26];
        int f[] = new int[26];
        int n = s1.length();
        int m = s2.length();

        if(n > m) return false;
        // Frequency of s1
        for(int i = 0; i < n; i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        int i = 0;

        for(int j = 0; j < m; j++) {

            // Add current character
            f[s2.charAt(j) - 'a']++;

            // Window size becomes n
            if(j - i + 1 == n) {

                if(Arrays.equals(freq, f)) {
                    return true;
                }

                // Remove leftmost character
                f[s2.charAt(i) - 'a']--;
                i++;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna