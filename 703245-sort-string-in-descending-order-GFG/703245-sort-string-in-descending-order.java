class Solution {
    public String reverseSort(String s) {
        char arr[] = s.toCharArray();
        Arrays.sort(arr);

        StringBuilder ans = new StringBuilder();
        for(int i=arr.length-1;i>=0;i--){
            ans.append(arr[i]);
        }
        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna