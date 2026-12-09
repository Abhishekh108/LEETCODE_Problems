class Solution {
    public ArrayList<Integer> sortByFreq(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Calculate frequency
        for (int ele : arr) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        // Store character
        ArrayList<Integer> al = new ArrayList<>(map.keySet());

        // Sort according to frequency
        //arr[] = [5, 5, 4, 6, 4]
        //    < 5-2, 4-2, 6-1>
        //<key value>
        Collections.sort(al, (a,b)->{ //sort 
            if(map.get(a) !=map.get(b)) return map.get(b)-map.get(a);
            return a-b; //if freq is same then sort acc to number
        });

        // Store final answer
        ArrayList<Integer> ans = new ArrayList<>();

        for (int ele : al) {
            int freq = map.get(ele);

            for (int i = 0; i < freq; i++) {
                ans.add(ele);
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna