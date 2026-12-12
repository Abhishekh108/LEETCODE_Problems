class Solution {
    public int getCount(int[] arr, int x, int y) {
        int first = -1;
        int last = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x && first == -1) {
                first = i;
            }

            if (arr[i] == y) {
                last = i;
            }
        }

        if (first == -1 || last == -1 || first == last) {
            return -1;
        }

        return Math.abs(last - first) - 1;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna