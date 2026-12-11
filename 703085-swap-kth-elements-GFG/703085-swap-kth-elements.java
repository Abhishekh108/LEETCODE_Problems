
class Solution {
    public void swapKth(List<Integer> arr, int k) {
        // code here
        //Collections.swap(list, k-1, arr.length-k);
        int temp=arr.get(k-1);
        arr.set(k-1,arr.get(arr.size()-k));
        arr.set((arr.size()-k),temp);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna