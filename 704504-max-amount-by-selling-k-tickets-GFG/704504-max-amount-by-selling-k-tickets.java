class Solution {
    public int maxAmount(int[] arr,int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:arr) pq.add(i);

        long sum=0;
        int mod=1000000007;

        while(k>0 && !pq.isEmpty()){
            int x=pq.poll();
            sum=(sum+x)%mod;
            if(x>1) pq.add(x-1);
            k--;
        }

        return (int)sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna