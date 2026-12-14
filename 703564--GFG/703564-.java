class Solution {
    public boolean isStringExist(String s, String[] arr) {
        for(int i=0; i<arr.length; i++){
            String str = arr[i];
            int count = 0;

            if(s.length() == str.length()){
                for(int j=0; j<str.length(); j++){
                    if(s.charAt(j) != str.charAt(j)){
                        count++;
                    }
                }

                if(count == 1){
                    return true;
                }
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna