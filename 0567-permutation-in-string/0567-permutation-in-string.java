import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();
        if(n > m) return false;
        char a[] = s1.toCharArray();
        Arrays.sort(a);
        String str = new String(a);
        for(int i = 0; i <= m - n; i++) {
            String temp = s2.substring(i, i + n);
            char b[] = temp.toCharArray();
            Arrays.sort(b);
            if(Arrays.equals(a, b)) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna