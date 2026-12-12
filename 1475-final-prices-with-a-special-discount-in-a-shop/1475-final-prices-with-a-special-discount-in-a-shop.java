class Solution {
    public int[] finalPrices(int[] prices) {
        //(buy ith items)where j is the minimum index such that j > i and prices[j] <= prices[i].
        Stack<Integer> stack= new Stack<>();
        int arr[]= new int [prices.length];
        for(int i=prices.length-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek()>prices[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                arr[i]=prices[i];
                stack.push(prices[i]);
            }
            else{
                arr[i]=prices[i]-stack.peek();
                stack.push(prices[i]);
            }
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna