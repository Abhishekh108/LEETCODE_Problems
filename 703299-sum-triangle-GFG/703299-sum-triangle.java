class Solution {
    public ArrayList<Integer> getTriangle(int[] arr) {
        ArrayList<Integer> ans=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            list.add(arr[i]);
        }

        while(list.size()>0){
            ans.addAll(0,list);

            ArrayList<Integer> temp=new ArrayList<>();
            for(int i=0;i<list.size()-1;i++){
                temp.add(list.get(i)+list.get(i+1));
            }

            list=temp;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna