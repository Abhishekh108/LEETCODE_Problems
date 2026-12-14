class Solution {
    static int[] prevSmaller(int[] arr) {
        int n=arr.length;
        int prevS[]=new int[n];
        Stack<Integer> stack= new Stack<>();

        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && arr[i]<=arr[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                prevS[i]=-1;
                stack.push(i);
            }
            else{
                prevS[i]=stack.peek();
                stack.push(i);
            }
        }
        return prevS;
    }

    static int[] nextSmaller(int[] arr) {
        int n=arr.length;
        int nextS[]=new int[n];
        Arrays.fill(nextS,n);
        Stack<Integer> stack= new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[i]<=arr[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                nextS[i]=n;
                stack.push(i);
            }
            else{
                nextS[i]=stack.peek();
                stack.push(i);
            }
        }
        return nextS;
    }

    public int largestRectangleArea(int[] heights) {
        //[2,1,5,6,2,3]
        int prev[]=prevSmaller(heights);
        //[-1,-1,1,2,1,4]
        int next[]=nextSmaller(heights);
        int max=0;
        for(int i=0;i<heights.length;i++){
            int width=next[i]-prev[i]-1;
            int area=heights[i]*width;
            max=Math.max(max,area);
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna