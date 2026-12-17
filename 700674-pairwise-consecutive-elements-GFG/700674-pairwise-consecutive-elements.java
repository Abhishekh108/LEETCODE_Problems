class Solution {
    public boolean pairWiseConsecutive(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<>();
        boolean ans = true;

        int extra = 0;
        if(st.size() % 2 != 0) {
            extra = st.pop();
        }

        while(st.size() > 1) {
            int a = st.pop();
            int b = st.pop();

            if(Math.abs(a - b) != 1) {
                ans = false;
            }

            temp.push(a);
            temp.push(b);
        }

        while(!temp.isEmpty()) {
            st.push(temp.pop());
        }

        if(st.size() % 2 != 0) {
            st.push(extra);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna