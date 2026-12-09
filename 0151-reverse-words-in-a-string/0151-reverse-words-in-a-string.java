class Solution {
    public String reverseWords(String s) {
        s.trim();
        int left=0;
        int n=s.length()-1;
        int right=s.length()-1;

        //remvove the leading zeros
        // while(left<=right && s.charAt(left)==' '){
        //     left++;
        // }
        // while(right>=left && s.charAt(right)==' '){
        //     right--;
        // }
        
        // now putting the  numbers
        String ans = "";
        int i = left;


        while(i<=right){
            if(s.charAt(i) !=' '){
                i++;
            }
            //the  sky
            //   i
            else{
                if(left< i) ans = s.substring(left,i)+" "+ ans;
                while(i<=right && s.charAt(i)==' '){
                    i++;
                }
                left=i;  
            }
            

             
        }
        if (left < i) {
            ans = s.substring(left, i) + " " + ans;
        }
        return ans.trim();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna