
class Solution {
     public boolean isDistinct(int[] arr) {
         HashSet<Integer> set = new HashSet<>();

         for(int i = 0; i < arr.length; i++) {
             if(set.contains(arr[i])) {
                 return false;
             }
             set.add(arr[i]);
         }
         return true;
     }
 }

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna