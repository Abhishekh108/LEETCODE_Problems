class Solution {
    public boolean divisibleBy4(String s) {
        int n = s.length();

        if(n==1){
            return (s.charAt(0)-'0')%4==0;
        }

        int num = (s.charAt(n-2)-'0')*10 + (s.charAt(n-1)-'0');

        return num%4==0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna