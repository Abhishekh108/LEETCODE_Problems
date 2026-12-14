class Solution {
    public String orderlyQueue(String s, int k) {
        if(k > 1) {
            char arr[] = s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        else {
            String ans = s;
            for(int i = 0; i < s.length(); i++) {
                String s1 = s.substring(i) + s.substring(0, i);
                if(s1.compareTo(ans) < 0) {
                    ans = s1;
                }
            }
            return ans;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna