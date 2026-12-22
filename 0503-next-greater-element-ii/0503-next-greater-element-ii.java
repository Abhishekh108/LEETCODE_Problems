class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        for(int i= nums.length-1;i>=0;i--){
            stack.push(nums[i]);
        }
        ArrayList<Integer> ans= new ArrayList<>();
        
        for(int i=nums.length-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek()<=nums[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                ans.add(0,-1);
                stack.push(nums[i]);
            }
            else{
                ans.add(0,stack.peek());
                stack.push(nums[i]);
            }
        }
        int arr[]= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=ans.get(i);
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna