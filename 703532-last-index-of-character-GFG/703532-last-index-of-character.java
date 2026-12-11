class Solution {
    int lastIndex(String s, char c) {
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)==c){
                return i;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna