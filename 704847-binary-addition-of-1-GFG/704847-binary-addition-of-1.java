class Solution {
    String binaryAdd(String s) {
        StringBuilder sb = new StringBuilder(s);

        int i = sb.length()-1;

        while(i >= 0 && sb.charAt(i) == '1'){
            sb.setCharAt(i, '0');
            i--;
        }

        if(i >= 0){
            sb.setCharAt(i, '1');
        }
        else{
            sb.insert(0, '1');
        }

        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna