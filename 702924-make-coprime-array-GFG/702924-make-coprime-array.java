class Solution {
    public int countCoPrime(int[] arr) {
        int count=0;
        for(int i=0;i<arr.length-1;i++){
            int a=arr[i];
            int b=arr[i+1];
            while(b!=0){
                int temp=b;
                b=a%b;
                a=temp;
            }
            if(a!=1){
                count++;
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna