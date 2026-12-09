class Solution {
    public String breakPalindrome(String s) {
        if(s.length()==1) return "";
        char arr[]= s.toCharArray();
        for(int i=0;i<s.length()/2;i++){
            if(arr[i] !='a'){
                arr[i]='a';
                return new String(arr); 
            }

        }
        arr[arr.length-1] = 'b';
        return new String(arr);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna