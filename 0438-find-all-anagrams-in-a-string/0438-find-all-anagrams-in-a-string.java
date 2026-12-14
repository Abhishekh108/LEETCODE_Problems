class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans= new ArrayList<>();
        if(s.length() < p.length()) return ans;
        int freq[]= new int[26];
        int f[]= new int [26];
        for(int i=0;i<p.length();i++){
            char ch= s.charAt(i);
            freq[ch-'a']++;
            char c= p.charAt(i);
            f[c-'a']++;
        }
        if(Arrays.equals(freq,f)){
            ans.add(0);
        }
        for(int i=p.length();i<s.length();i++){
            char ch= s.charAt(i);
            freq[ch-'a']++;
            freq[s.charAt(i-p.length())-'a']--;
            if(Arrays.equals(freq,f)){
            ans.add(i-p.length()+1);
            }
        }
        return ans;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna