class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]<min1){
                min2=min1;
                min1=arr[i];
            }
            else if(arr[i]<min2 && arr[i]!=min1){
                min2=arr[i];
            }
        }

        ArrayList<Integer> ans=new ArrayList<>();

        if(min2==Integer.MAX_VALUE){
            ans.add(-1);
            return ans;
        }

        ans.add(min1);
        ans.add(min2);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna