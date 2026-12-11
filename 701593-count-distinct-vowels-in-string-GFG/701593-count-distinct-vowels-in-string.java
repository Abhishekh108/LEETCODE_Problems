class Solution {
    public int countVowels(String s) {
        int arr[]=new int[5];

        for(char ch : s.toCharArray()){
            if(ch=='a') arr[0]=1;
            else if(ch=='e') arr[1]=1;
            else if(ch=='i') arr[2]=1;
            else if(ch=='o') arr[3]=1;
            else if(ch=='u') arr[4]=1;
        }

        int count=0;

        for(int i=0;i<5;i++){
            count+=arr[i];
        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna