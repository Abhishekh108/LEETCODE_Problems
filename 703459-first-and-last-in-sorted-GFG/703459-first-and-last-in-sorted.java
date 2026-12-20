class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        int n = arr.length;
        int first = -1;
        int last = -1;
        int low = 0, high = n - 1;
        // First occurrence
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] == x) {
                first = mid;
                high = mid - 1;
            }
            else if(arr[mid] < x) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        low = 0;
        high = n - 1;
        // Last occurrence
        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(arr[mid] == x) {
                last = mid;
                low = mid + 1;
            }
            else if(arr[mid] < x) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(first);
        ans.add(last);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna