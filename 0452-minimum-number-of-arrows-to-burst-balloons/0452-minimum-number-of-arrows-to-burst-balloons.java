class Solution {
    public int findMinArrowShots(int[][] arr) {
        Arrays.sort(arr,(a,b)->Integer.compare(a[1],b[1]));

        int overlap=0;
        int lastend= arr[0][1];
        for(int i=1;i<arr.length;i++){
            if(arr[i][0]<=lastend){
                //collision
                overlap++;
                //lastend=Math.min(lastend,arr[i][1]);
            }
            else{
                //update lastend
                lastend=arr[i][1];
            }
            
        }
        return arr.length-overlap;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna