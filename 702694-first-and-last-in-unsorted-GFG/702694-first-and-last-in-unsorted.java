class Solution {
    public ArrayList<Integer> findIndex(int[] arr, int key) {
        ArrayList<Integer> ans = new ArrayList<>();

        int first=-1;
        int last=-1;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                first=i;
                break;
            }
        }

        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]==key){
                last=i;
                break;
            }
        }

        ans.add(first);
        ans.add(last);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna