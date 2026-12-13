class Solution {
    public ArrayList<Integer> customSort(int[] arr) {
        int n = arr.length;
        int mid = n/2;

        Arrays.sort(arr, 0, mid);
        Arrays.sort(arr, mid, n);

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<mid; i++){
            ans.add(arr[i]);
        }

        for(int i=n-1; i>=mid; i--){
            ans.add(arr[i]);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna