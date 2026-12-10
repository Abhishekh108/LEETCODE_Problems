class Solution {
    ArrayList<Integer> search(String pat, String txt) {

        ArrayList<Integer> al = new ArrayList<>();

        int n = txt.length();
        int m = pat.length();

        long base = 256;

        long phash = 0;
        long thash = 0;
        long power = 1;

        // Calculate power
        for (int i = 1; i < m; i++) {
            power = power * base;
        }

        // Calculate first window hash
        for (int i = 0; i < m; i++) {
            thash = thash * base + txt.charAt(i);
            phash = phash * base + pat.charAt(i);
        }

        // Check first window
        if (thash == phash) {
            if (txt.substring(0, m).equals(pat)) {
                al.add(0);
            }
        }

        // Sliding window
        for (int i = m; i < n; i++) {

            // Remove outgoing character
            thash = thash - (power * txt.charAt(i - m));

            // Shift remaining characters
            thash = thash * base;

            // Add incoming character
            thash = thash + txt.charAt(i);

            // Check hash
            if (thash == phash) {

                int start = i - m + 1;

                if (txt.substring(start, start + m).equals(pat)) {
                    al.add(start);
                }
            }
        }

        return al;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna