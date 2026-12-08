class Solution {
    public int[][] merge(int[][] intervals) {
        
        ArrayList< int[]> list = new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        //list.add(intervals[0]);
        for(int interval[] : intervals){
            int start= interval[0];
            int end=interval[1];       //[1 4]  start=5
            if(list.size()==0 || list.get(list.size()-1)[1]<start){
                list.add(interval);
            }
            else{
                //overlapping condition
                // int lastend=list.get(list.size()-1)[1];
                // lastend= Math.max(lastend,end);  mistakr
                list.get(list.size()-1)[1]= Math.max(list.get(list.size()-1)[1], end);
            }
        }
        int ans[][]= new int[list.size()][2];
        for(int i=0;i< ans.length;i++){
            ans[i]=list.get(i);
        }
    return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna