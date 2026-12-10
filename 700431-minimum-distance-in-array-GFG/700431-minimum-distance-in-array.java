class Solution {
    int minDist(int arr[], int x, int y) {
        int a=-1,b=-1;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                a=i;
                if(b!=-1) min=Math.min(min,Math.abs(a-b));
            }
            else if(arr[i]==y){
                b=i;
                if(a!=-1) min=Math.min(min,Math.abs(a-b));
            }
        }

        if(min==Integer.MAX_VALUE) return -1;

        return min;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna