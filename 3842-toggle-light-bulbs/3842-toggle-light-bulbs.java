class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        List<Integer> ans =new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
            }
            else{
                set.remove(bulbs.get(i));
            }
        }
        for(int x : set){
            ans.add(x);
        }
        Collections.sort(ans);
        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna