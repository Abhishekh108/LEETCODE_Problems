class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n == 0) return true;
        int i = 0;
        while(i < flowerbed.length) {
            if(flowerbed[i] == 1) {
                i = i + 2;
            }
            else if(i == flowerbed.length-1 || flowerbed[i+1] != 1) {
                n--;
                flowerbed[i] = 1;
                i = i + 2;
            }

            else {
                i = i + 1;
            }

            if(n <= 0) return true;
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna