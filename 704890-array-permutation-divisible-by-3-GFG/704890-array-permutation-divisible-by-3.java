class Solution {
    public boolean isPossible(int[] arr) {
        int sum = 0;

        for(int i = 0; i < arr.length; i++) {
            int num = arr[i];

            while(num > 0) {
                sum += num % 10;
                num = num / 10;
            }
        }

        return sum % 3 == 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna