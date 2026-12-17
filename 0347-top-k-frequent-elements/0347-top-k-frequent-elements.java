class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
        //       
        for(int ele : nums){
            map.put(ele, map.getOrDefault(ele,0)+1);
        }
        //< 1:4 3:3 ""
        ArrayList<Integer> al= new ArrayList<>(map.keySet());
        Collections.sort(al,(a,b)->map.get(b)-map.get(a));
    
         int ans[]= new int [k];
        
        for(int i=0;i<k;i++){
            ans[i]=al.get(i);
        }
        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna