class Solution {

    int fib(int n) {
        if(n == 0) return 0;
        if(n == 1) return 1;

        return fib(n-1) + fib(n-2);
    }

    public ArrayList<Integer> fibonacciNumbers(int n) {

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            ans.add(fib(i));
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna