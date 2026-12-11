class Solution {
    int[] getMoreAndLess(int[] arr, int target) {

        int less=0;
        int more=0;

        for(int ele:arr){
            if(ele > target){
                more++;
            }
            else if (ele <target){
                less++;
            }
            else{
                less++;
                more++;
            }
        }

        return new int[]{less,more};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna