class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int arr[]=new int[n+2];
        for(int i[]:bookings){
            int to= i[0];
            int from= i[1];
            int val=i[2];
            arr[to] +=val;
            arr[from+1] -=val;
        }
        int ans[]= new int[n];
        for(int i=1;i<=n;i++){
            arr[i]+=arr[i-1];
            ans[i-1]=arr[i];
        }
        
        
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna