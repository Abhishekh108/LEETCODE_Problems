class Solution {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        // code here
        ArrayList<Integer>ans= new ArrayList<>();
                Stack<Integer> stack = new Stack<>();
                for(int i=0;i<arr.length;i++){
                    while(!stack.isEmpty() && stack.peek()<=arr[i]){
                        stack.pop();
                    }
                    if(stack.isEmpty()){
                        stack.push(arr[i]);
                        ans.add(-1);

                    }
                    else{
                        ans.add(stack.peek());
                        stack.push(arr[i]);
                    }
                }
                return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna