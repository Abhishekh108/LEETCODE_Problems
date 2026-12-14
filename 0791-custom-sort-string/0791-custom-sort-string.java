class Solution {
    public String customSortString(String order, String s) {
        int freq[]= new int [26];
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            freq[ch-'a']++;
        } 
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<order.length();i++){
            int ch= order.charAt(i)-'a';
            int n=freq[ch];
            for(int j=0;j<n;j++){
                sb.append(order.charAt(i));
                freq[order.charAt(i)-'a']--;
            }
        }
        for(int i=0;i<26;i++){
            while(freq[i]>0){
                sb.append((char)(i+'a'));
                freq[i]--;
            }
        }

        return sb.toString();

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna