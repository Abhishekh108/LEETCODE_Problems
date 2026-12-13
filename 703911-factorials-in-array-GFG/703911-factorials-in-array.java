class Solution {
    public List<Integer> factorialNumbers(List<Integer> arr) {
        List<Integer> ans = new ArrayList<>();

        for(int i=0;i<arr.size();i++){
            int num=arr.get(i);
            long fact=1;
            for(int j=1;j<=num;j++){
                fact=fact*j;

                if(fact==num){
                    ans.add(num);
                    break;
                }
                if(fact>num){
                    break;
                }
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna