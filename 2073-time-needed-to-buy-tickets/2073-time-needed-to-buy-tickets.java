class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q= new LinkedList<>();
        int n= tickets.length;
        for(int i=0;i<n;i++){
            q.add(i);
        }
        int time=0;

        while(!q.isEmpty()){
            int idx=q.poll();

            tickets[idx]--;
            if(tickets[idx]>0){
                q.add(idx);
            }
            time++;
            if(tickets[k]==0) return time;
        }
        return time;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna