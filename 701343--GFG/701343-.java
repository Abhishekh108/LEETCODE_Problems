class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        Stack<Integer> stack = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--){
            
            while(!stack.isEmpty() &&  stack.peek()<=arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                stack.push(arr[i]);
                ans.add(0,-1);
            }
            else{
                ans.add(0,stack.peek());
                stack.add(arr[i]);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna