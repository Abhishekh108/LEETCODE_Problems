class Solution {
    public String getLongestPal(String s) {
        // code here
        int start=0;
        int maxlen=1;
        int n=s.length();
        
        for(int i=0;i<n ;i++){
            //considering odd
            int left=i;
            int right=i;
            while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
                if(right-left +1 > maxlen){
                    start=left;
                    maxlen=right-left+1;
                }
                
                left--;
                right++;
            }
            
            //considering even length palindrome
             left=i;
             right=i+1;
            while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
                if(right-left +1 > maxlen){
                    start=left;
                    maxlen=right-left+1;
                }
                left--;
                right++;
            }
            
        }
        return s.substring(start,start + maxlen);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna