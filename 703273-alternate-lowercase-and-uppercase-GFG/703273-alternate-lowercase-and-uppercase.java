class Solution {
    public String altCase(String str) {
        String s="";

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(i%2==0){
                if(str.charAt(0)>='a' && str.charAt(0)<='z'){
                    s+=Character.toLowerCase(ch);
                }
                else{
                    s+=Character.toUpperCase(ch);
                }
            }
            else{
                if(str.charAt(0)>='a' && str.charAt(0)<='z'){
                    s+=Character.toUpperCase(ch);
                }
                else{
                    s+=Character.toLowerCase(ch);
                }
            }
        }

        return s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna