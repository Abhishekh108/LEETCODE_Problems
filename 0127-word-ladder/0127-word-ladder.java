class Solution {
    public int ladderLength(String beginword,String endword,List<String> wordlist) {
        if(wordlist.contains(endword)==false) return 0;
        HashSet<String> set=new HashSet<>(wordlist);
        Queue<String> q=new LinkedList<>();
        int ans=0;
        q.add(beginword);
        set.remove(beginword);

        while(!q.isEmpty()){
            int size=q.size();
            ans++;

            for(int i=0;i<size;i++){
                String curr=q.poll();
                if(curr.equals(endword)) return ans;

                char arr[]=curr.toCharArray();

                for(int j=0;j<arr.length;j++){
                    char org=arr[j];

                    for(char ch='a';ch<='z';ch++){
                        arr[j]=ch;
                        String next=new String(arr);

                        if(set.contains(next)){
                            q.add(next);
                            set.remove(next);
                        }
                    }
                    arr[j]=org;
                }
            }
        }
        return 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna