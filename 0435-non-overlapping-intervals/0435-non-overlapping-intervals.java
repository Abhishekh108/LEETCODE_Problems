class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int remove = 0;
        int last = intervals[0][1];
        for(int i = 1; i < intervals.length; i++) {
            if(last > intervals[i][0]) {
                remove++;
                // Keep the interval that ends earlier  but if we sort by last then no need of sun 
                last = Math.min(last, intervals[i][1]);
            }
            else {
                last = intervals[i][1];
            }
        }

        return remove;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna