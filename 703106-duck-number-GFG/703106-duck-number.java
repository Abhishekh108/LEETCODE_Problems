class Solution {
    public boolean checkDuck(String s) {
        // code here
         if(s.charAt(0)=='0') return false;
        for(int i=1 ;i<s.length();i++){
           if(s.charAt(i)=='0'){
               return true;
           }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna