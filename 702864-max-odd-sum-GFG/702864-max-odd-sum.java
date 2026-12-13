class Solution {
    public int findMaxOddSum(int[] arr) {
        int sum=0;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                sum+=arr[i];
                if(arr[i]%2!=0){
                    min=Math.min(min,arr[i]);
                }
            }
            else if(arr[i]<0 && arr[i]%2!=0){
                max=Math.max(max,arr[i]);
            }
        }

        if(sum%2!=0){
            return sum;
        }

        int ans=Integer.MIN_VALUE;

        if(min!=Integer.MAX_VALUE){
            ans=Math.max(ans,sum-min);
        }

        if(max!=Integer.MIN_VALUE){
            ans=Math.max(ans,sum+max);
        }

        return ans==Integer.MIN_VALUE?-1:ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna