class Solution {
 int extractMaximum(String s) {
 int ans = -1;
 int num = 0;
 boolean inNum = false;
 for (int i = 0; i <= s.length(); i++) {
 if (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
 num = num * 10 + (s.charAt(i) - '0');
 inNum = true;
 } else {
 if (inNum && num > ans) {
 ans = num;
 }
 num = 0;
 inNum = false;
 }
 }
 return ans;
 }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna