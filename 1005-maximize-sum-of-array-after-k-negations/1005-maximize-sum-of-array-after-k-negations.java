class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i : nums) {
            pq.add(i);
        }
        while(k > 0) {
            int n = pq.poll();
            if(n < 0) {
                pq.add(n * -1);
                k--;
            }
            else if(n > 0) {
                if(k % 2 == 0) {
                    pq.add(n);
                }
                else {
                    pq.add(-n);
                }
                break;
            }
            else {
                //pq.add(0);
                break;
            }
        }

        int sum = 0;

        while(!pq.isEmpty()) {
            sum += pq.poll();
        }

        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna