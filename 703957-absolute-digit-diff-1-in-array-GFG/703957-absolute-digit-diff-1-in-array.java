class Solution {
    int[] getDigitDiff1AndLessK(int[] arr, int k) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            if (num >= k || num < 10) {
                continue;
            }

            boolean flag = true;

            while (num > 9) {
                int a = num % 10;
                int b = (num / 10) % 10;

                if (Math.abs(a - b) != 1) {
                    flag = false;
                    break;
                }

                num = num / 10;
            }

            if (flag) {
                list.add(arr[i]);
            }
        }

        int ans[] = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna