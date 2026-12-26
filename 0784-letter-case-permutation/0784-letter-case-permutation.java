class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> letterCasePermutation(String s) {
        find(s, 0, "");
        return ans;
    }

    public void find(String s, int i, String curr) {
        if(i == s.length()) {
            ans.add(curr);
            return;
        }

        char ch = s.charAt(i);

        if(Character.isDigit(ch)) {
            find(s, i + 1, curr + ch);
        }
        else {
            find(s, i + 1, curr + Character.toLowerCase(ch));
            find(s, i + 1, curr + Character.toUpperCase(ch));
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna