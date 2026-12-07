class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        // cod here
        ArrayList<Integer> ans= new ArrayList<>();
        int prefix[]= new  int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=arr[i]+prefix[i-1];
        }
        for(int temp[]: queries){
            int start= temp[0]-1;
            int end= temp[1]-1;
            
            if(start==0){
                ans.add(prefix[end]);
            }
            else{
                ans.add(prefix[end]-prefix[start-1]);
            }
        }
        return ans;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna