class Solution {
    public int kthItem(int[] a, int[] b, int k) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < b.length; j++) {
                set.add(a[i] + b[j]);
            }
        }
        if(set.size() < k) return -1;
        int count = 0;
        for(int num : set) {
            count++;
            if(count == k) return num;
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna