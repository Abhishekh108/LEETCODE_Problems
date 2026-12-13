class Solution {
    ArrayList<Integer> addOne(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]<9){
                arr[i]++;

                for(int j=0;j<arr.length;j++){
                    ans.add(arr[j]);
                }
                return ans;
            }

            arr[i]=0;
        }

        ans.add(1);

        for(int i=0;i<arr.length;i++){
            ans.add(arr[i]);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna