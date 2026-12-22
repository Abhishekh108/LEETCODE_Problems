class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);

        for(int i=0;i<arr.length;i++){
            int k=i+1;
            int j=arr.length-1;
            if(i>0 && arr[i]==arr[i-1])continue;
            while(k<j){
            if(arr[i]+arr[j]+arr[k]==0){
                ArrayList<Integer> al= new ArrayList<>();
                al.add(arr[i]); al.add(arr[k]); al.add(arr[j]);
                ans.add(al);
                k++;
                j--;
                while(k<j && arr[k-1]==arr[k]){
                    k++;
                }
                while(j>k && arr[j]==arr[j+1]){
                    j--;
                }
            }
            else if(arr[i]+arr[j]+arr[k] < 0){
                k++;
            }
            else{
                j--;
            }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna