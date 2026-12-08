class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int max=0;
        //0 <= fromi < toi <= 1000
        for(int i=0;i<trips.length;i++){
            max=Math.max(max,trips[i][2]);
        }
        int arr[]= new int [max+1];

        for(int trip[]:trips ){
            int num=trip[0];
            int from=trip[1];
            int to=trip[2];
            arr[from] += num;
            arr[to] -=num;
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum +=arr[i];
            if(sum>capacity) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna