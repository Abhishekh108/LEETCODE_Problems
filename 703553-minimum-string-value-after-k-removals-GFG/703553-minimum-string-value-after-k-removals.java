class Solution {
    int minValue(String s, int k) {
        int arr[]=new int[26];

        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }

        for(int j=0;j<k;j++){
            
            //each time find index with maximum freq
            int max=0;
            int idx=-1;
            for(int i=0;i<26;i++){
                if(arr[i]>max){
                    max=arr[i];
                    idx=i;
                }
            }
            if(idx !=-1){
                arr[idx]--;
            }
        }
        int ans=0;
        for( int ele: arr){
            ans += ele*ele;
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna