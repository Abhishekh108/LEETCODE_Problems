class Solution {
    int parent[];

    public int find(int x) {
        if(x != parent[x]) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean union(int x, int y) {
        int rootx = find(x);
        int rooty = find(y);

        if(rootx != rooty) {
            parent[rootx] = rooty;
            return false;
        }

        return true;
    }

    public int[] findRedundantConnection(int[][] arr) {

        int n = arr.length;
        parent = new int[n + 1];

        for(int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        for(int i = 0; i < n; i++) {

            int x = arr[i][0];
            int y = arr[i][1];

            if(union(x, y)) {
                return arr[i];
            }
        }

        return new int[0];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna