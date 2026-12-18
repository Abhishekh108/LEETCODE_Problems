
class Solution {
    public String decodeString(String s) {
        Stack<Integer> num = new Stack<>();
        Stack<String> st = new Stack<>();

        String curr = "";
        int n = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                n = n * 10 + (ch - '0');
            }
            else if(ch == '[') {
                num.push(n);
                st.push(curr);

                n = 0;
                curr = "";
            }
            else if(ch == ']') {
                int count = num.pop();
                String prev = st.pop();

                String temp = "";
                for(int j = 0; j < count; j++) {
                    temp += curr;
                }

                curr = prev + temp;
            }
            else {
                curr += ch;
            }
        }

        return curr;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna