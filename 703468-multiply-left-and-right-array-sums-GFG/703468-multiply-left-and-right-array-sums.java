class Solution {
    public int multiply(int[] arr) {
        // code here
        //int left[]= new int[arr.length %2];
        int left=0;
        int right=0;
        for(int i=0;i<arr.length;i++){
            if(i<(arr.length /2)){
                left+=arr[i];
            }
            else{
                right +=arr[i];
            }
        }
        //System.out.print(left);
        return left*right;
        
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna