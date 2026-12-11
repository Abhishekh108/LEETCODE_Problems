class Solution {
    public String transformString(String s) {

        String ans = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch>='a' && ch<='z'){
                ch = (char)('z'-(ch-'a'));
            }
            else{
                ch = (char)('Z'-(ch-'A'));
            }

            ans += ch;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna