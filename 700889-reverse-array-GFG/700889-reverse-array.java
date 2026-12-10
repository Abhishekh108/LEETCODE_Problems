class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int i=0; 
        int j=arr.length-1;
        while(i<j){
            arr[i]=arr[i]+arr[j];
            arr[j]= arr[i]-arr[j];
            arr[i]= arr[i]-arr[j];
            i++;
            j--;
        }
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna