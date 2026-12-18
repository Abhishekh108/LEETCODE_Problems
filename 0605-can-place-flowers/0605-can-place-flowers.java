class Solution {
    public boolean canPlaceFlowers(int[] arr, int n) {
        if(n == 0) return true;
        int size= arr.length;
        int i = 1;
        if(arr[0]==0 && arr.length==1) return true;
        if(arr[0]==0 && arr[1]==0){
            arr[0]=1;
            n--;
        }
        if(n <= 0) return true;

        while(i < arr.length-1) {
            if(arr[i] == 1) {
                i = i + 2;
            }
            else if(arr[i]==0 && arr[i-1]==0 && arr[i+1]==0){
                arr[i]=1;
                n--;
                i=i+2;
            }
            else{
                i++;
            }
            if(n <= 0) return true;
        }
        if(arr[size-1]==0 && arr[size-2]==0){
            arr[size-1]=1;
            n--;
            if(n <= 0) return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna