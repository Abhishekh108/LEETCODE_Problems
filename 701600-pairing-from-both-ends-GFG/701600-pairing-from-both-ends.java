class Solution {
    public ArrayList<ArrayList<Integer>> arrayOfPairs(int[] arr) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();

        int i=0;
        int j=arr.length-1;

        while(i<=j){
            ArrayList<Integer> temp=new ArrayList<>();
            temp.add(arr[i]);
            temp.add(arr[j]);
            ans.add(temp);
            i++;
            j--;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna