class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();
        // Count frequency of every string
        for(int i = 0; i < arr.length; i++) {
            String s = arr[i];
            if(map.containsKey(s)) {
                map.put(s, map.get(s) + 1);
            }
            else {
                map.put(s, 1);
            }
        }

        // Find kth distinct string
        for(int i = 0; i < arr.length; i++) {
            String s = arr[i];
            if(map.get(s) == 1) {
                k--;

                if(k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna