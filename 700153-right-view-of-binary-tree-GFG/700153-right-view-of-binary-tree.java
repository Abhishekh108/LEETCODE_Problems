/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}
*/

class Solution {

    void help(Node root, int level, ArrayList<Integer> ans) {
        if(root == null) return;

        // First node visited at this level
        if(level == ans.size()) {
            ans.add(root.data);
        }

        // Visit right first
        help(root.right, level + 1, ans);

        // Then visit left
        help(root.left, level + 1, ans);
    }

    public ArrayList<Integer> rightView(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();

        help(root, 0, ans);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna