class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int arr[]= new int[s.length()+1];
        String ans="";
        for(int shift[]: shifts){
            int start=shift[0];
            int end= shift[1];
            if(shift[2]==1){
                //forward
                arr[start]++;
                arr[end+1]--;
            }
            else{
                arr[start]--;
                arr[end+1]++;
            }
        }
         int sum=0;
        for(int i=0;i<arr.length-1;i++){
            //arr[i] += arr[i-1];
            sum+=arr[i];
            int newchar= ((s.charAt(i)-'a')+sum)% 26;
            if(newchar<0) newchar+=26;
            ans += (char)('a'+newchar);
        }
        // for(int i=0;i<arr.length-1;i++){
        //     int a= s.charAt(i)-'a';
        //     a +=arr[i]
        // }
        
        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna