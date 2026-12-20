class Solution {
    public ArrayList<Integer> changeBits(int n) {

        int temp = n;
        int num = 0;

        if(n == 0) {
            num = 1;
        }
        else {
            while(temp > 0) {
                num = (num << 1) | 1;
                temp = temp >> 1;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(num - n);
        ans.add(num);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna