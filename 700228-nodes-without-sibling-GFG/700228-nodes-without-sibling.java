/* Definition of Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};
*/

class Solution {

    void help(Node root, List<Integer> ans) {
        if(root == null) return;

        if(root.left != null && root.right == null) {
            ans.add(root.left.data);
        }

        if(root.right != null && root.left == null) {
            ans.add(root.right.data);
        }

        help(root.left, ans);
        help(root.right, ans);
    }

    public List<Integer> noSibling(Node root) {
        List<Integer> ans = new ArrayList<>();

        help(root, ans);

        if(ans.size() == 0) {
            ans.add(-1);
        }

        Collections.sort(ans);

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna