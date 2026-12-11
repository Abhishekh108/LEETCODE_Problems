class Solution {
    public static boolean palindrome(String s){
        int i=0; int j= s.length()-1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static boolean isPalinArray(int[] arr) {
        // code here.
        for(int ele: arr){
            String s =""+ele;
            if(! palindrome(s)) return false ;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna