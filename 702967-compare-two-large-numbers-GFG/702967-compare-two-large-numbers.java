class Solution {
    int check(String a, String b) {
        int i=0,j=0;

        while(i<a.length()-1 && a.charAt(i)=='0'){
            i++;
        }

        while(j<b.length()-1 && b.charAt(j)=='0'){
            j++;
        }

        a=a.substring(i);
        b=b.substring(j);

        if(a.length()<b.length()) return 1;
        if(a.length()>b.length()) return 2;

        if(a.equals(b)) return 3;

        if(a.compareTo(b)<0) return 1;

        return 2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna