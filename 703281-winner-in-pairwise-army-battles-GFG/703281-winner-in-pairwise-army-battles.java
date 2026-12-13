class Solution {
    public String countryAtWar(int[] arr1, int[] arr2) {
        int a=0, b=0;

        for(int i=0; i<arr1.length; i++){
            if(arr1[i] > arr2[i]){
                a++;
            }
            else if(arr1[i] < arr2[i]){
                b++;
            }
        }

        if(a>b){
            return "A";
        }
        else if(b>a){
            return "B";
        }
        else{
            return "DRAW";
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna