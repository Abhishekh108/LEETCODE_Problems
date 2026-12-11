class Solution {
    String firstAlphabet(String s) {
        // code here
        String ans="";
        String [] arr= s.split(" ");
        for(String ele : arr){
             char ch= ele.charAt(0);
             ans +=ch;
        }
        return ans;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna