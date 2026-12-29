class Solution {
    ArrayList<Integer> ans = new ArrayList<>();

    void help(Node root) {
        if(root == null) return;

        help(root.left);       // Left
        ans.add(root.data);    // Root
        help(root.right);      // Right
    }

    ArrayList<Integer> inOrder(Node root) {
        help(root);
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna