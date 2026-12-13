class Solution {
    static ArrayList<Integer> nextGreatest(int arr[]) {
        ArrayList<Integer> ans = new ArrayList<>();

        int max = -1;

        for(int i = arr.length-1; i >= 0; i--) {
            ans.add(0, max);

            if(arr[i] > max) {
                max = arr[i];
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna