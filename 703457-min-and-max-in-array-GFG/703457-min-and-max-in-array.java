class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int max=Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max) max= arr[i];
            if(arr[i]<min) min= arr[i];
        }
        ArrayList<Integer> ans= new ArrayList<>();
        ans.add(min);
        ans.add(max);
        
        return ans
        ;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna