class Solution {
    public boolean commonString(String[] s, String[] t) {
        for(int i=0;i<s.length;i++){
            for(int j=0;j<t.length;j++){
                if(s[i].equals(t[j])){
                    return true;
                }
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna