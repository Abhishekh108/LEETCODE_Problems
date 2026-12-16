/* Structure for Tree Node
class Node {
    int data;
    Node left, right;

    // Constructor
    Node(int val) {
        data = val;
        left = null;
        right = null;
    }
};
*/
class Solution {

    int help(Node root) {
        if(root == null) return 0;

        int oldValue = root.data;

        int left = help(root.left);
        int right = help(root.right);

        root.data = left + right;

        return oldValue + left + right;
    }

    public void toSumTree(Node root) {
        help(root);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna