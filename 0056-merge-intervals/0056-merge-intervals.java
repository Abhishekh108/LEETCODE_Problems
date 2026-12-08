class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> temp = new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        temp.add(intervals[0]);

        for(int i=1;i<intervals.length;i++){
            int last[]= temp.get(temp.size()-1); //java is not creating a new array its showing previous array
            int s1= last[0];
            int e1= last[1];
            int s2=intervals[i][0];
            int e2=intervals[i][1];

            if(s2<=e1){
                // collision
                last[0]=Math.min(s1,s2);
                last[1]=Math.max(e1,e2);
            }
            else{
                temp.add(intervals[i]);
            }

        }
        int ans[][]= new int[temp.size()][2];
        for(int i=0;i<temp.size();i++){
            ans[i]=temp.get(i);
        }
        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna