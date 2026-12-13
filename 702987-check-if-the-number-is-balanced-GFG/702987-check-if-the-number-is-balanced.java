class Sol {
    Boolean balancedNumber(String N) {
        int left = 0;
        int right = 0;
        int n = N.length();

        for(int i = 0; i < n / 2; i++) {
            left += N.charAt(i) - '0';
            right += N.charAt(n - 1 - i) - '0';
        }

        return left == right;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna