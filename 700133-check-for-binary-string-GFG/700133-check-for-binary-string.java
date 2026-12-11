class Solution {
    public boolean isBinary(String s) {
        // code here
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) !='1' && s.charAt(i) != '0'){
                return  false;
            }
        }
        return true;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna