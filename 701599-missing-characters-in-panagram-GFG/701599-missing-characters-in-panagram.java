class Solution {
    public static String missingPanagram(String s) {
        int arr[]=new int[26];

        for(int i=0;i<s.length();i++){
            char ch=Character.toLowerCase(s.charAt(i));

            if(ch>='a' && ch<='z'){
                arr[ch-'a']++;
            }
        }

        String ans="";
        for(int i=0;i<26;i++){
            if(arr[i]==0){
                ans+=(char)(i+'a');
            }
        }

        if(ans.length()==0) return "-1";

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna